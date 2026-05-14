<template>
  <div class="app-container">
    <el-card v-show="showSearch" class="card-margin-bottom">
      <el-form
        :model="queryParams"
        ref="queryForm"
        size="small"
        :inline="true"
        v-show="showSearch"
        label-width="68px"
        class="form-minus-bottom"
      >
        <el-form-item label="地块名称" prop="landName">
          <el-input
            v-model="queryParams.landName"
            placeholder="请输入地块名称"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="作物品种" prop="germplasmId">
          <el-select
            v-model="queryParams.germplasmId"
            placeholder="请选择作物品种"
            clearable
            @keyup.enter.native="handleQuery"
          >
            <el-option
              v-for="item in germplasmOptions"
              :key="item.germplasmId"
              :label="item.cropName"
              :value="item.germplasmId"
            />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card>
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button
            type="primary"
            plain
            icon="el-icon-plus"
            size="mini"
            @click="handleAdd"
            v-hasPermi="['agriculture:plantPlan:add']"
          >新增</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="success"
            plain
            icon="el-icon-edit"
            size="mini"
            :disabled="single"
            @click="handleUpdate"
            v-hasPermi="['agriculture:plantPlan:edit']"
          >修改</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="danger"
            plain
            icon="el-icon-delete"
            size="mini"
            :disabled="multiple"
            @click="handleDelete"
            v-hasPermi="['agriculture:plantPlan:remove']"
          >删除</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['agriculture:plantPlan:export']"
          >导出</el-button>
        </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>

      <el-table v-loading="loading" :data="plantPlanList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="计划 ID" align="center" prop="planId" />
        <el-table-column label="地块名称" align="center" prop="landName" />
        <el-table-column label="作物品种" align="center" prop="varietyName" />
        <el-table-column label="种植模式" align="center" prop="plantMode" />
        <el-table-column label="种植密度" align="center" prop="plantDensity">
          <template slot-scope="scope">
            <span>{{ scope.row.plantDensity }} 株/亩</span>
          </template>
        </el-table-column>
        <el-table-column label="垄距/株距" align="center" width="150">
          <template slot-scope="scope">
            <span>{{ scope.row.rowSpacing }}cm / {{ scope.row.plantSpacing }}cm</span>
          </template>
        </el-table-column>
        <el-table-column label="播种深度" align="center" prop="sowingDepth">
          <template slot-scope="scope">
            <span>{{ scope.row.sowingDepth }}cm</span>
          </template>
        </el-table-column>
        <el-table-column label="底肥/口肥" align="center" width="150">
          <template slot-scope="scope">
            <span>{{ scope.row.baseFertilizer }}/{{ scope.row.oralFertilizer }}斤/亩</span>
          </template>
        </el-table-column>
        <el-table-column label="图片" align="center" prop="plantImages" width="100">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-picture-outline"
              @click="handleViewImages(scope.row.plantImages)"
            >查看</el-button>
          </template>
        </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="180">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['agriculture:plantPlan:edit']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['agriculture:plantPlan:remove']"
            >删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      
      <pagination
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />
    </el-card>

    <!-- 添加或修改种植计划对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="900px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="140px">
        <el-row>
          <el-col :span="24">
            <el-form-item label="选择地块" prop="landId">
              <el-select
                v-model="form.landId"
                placeholder="请选择地块"
                filterable
                style="width: 100%"
                @change="handleLandChange"
              >
                <el-option
                  v-for="item in landOptions"
                  :key="item.landId"
                  :label="item.landName"
                  :value="item.landId"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="选择作物" prop="germplasmId">
              <el-select
                v-model="form.germplasmId"
                placeholder="请选择作物品种"
                filterable
                style="width: 100%"
                @change="handleGermplasmChange"
              >
                <el-option
                  v-for="item in germplasmOptions"
                  :key="item.germplasmId"
                  :label="item.cropName"
                  :value="item.germplasmId"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="种植模式" prop="plantMode">
              <el-input v-model="form.plantMode" placeholder="请输入种植模式" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="种植密度" prop="plantDensity">
              <el-input-number v-model="form.plantDensity" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">株/亩</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="种植垄距" prop="rowSpacing">
              <el-input-number v-model="form.rowSpacing" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">cm</span>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="种植株距" prop="plantSpacing">
              <el-input-number v-model="form.plantSpacing" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">cm</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="播种深度" prop="sowingDepth">
              <el-input-number v-model="form.sowingDepth" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">cm</span>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="滴灌带铺设深度" prop="dripDepth">
              <el-input-number v-model="form.dripDepth" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">cm</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="底肥用量" prop="baseFertilizer">
              <el-input-number v-model="form.baseFertilizer" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">斤/亩</span>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="口肥用量" prop="oralFertilizer">
              <el-input-number v-model="form.oralFertilizer" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">斤/亩</span>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-form-item label="种植计划图片" prop="plantImages">
              <image-upload v-model="form.plantImages" :limit="5" />
              <div class="upload-tip" style="margin-top: 5px; color: #909399; font-size: 12px;">
                请上传种植计划相关图片，最多 5 张
              </div>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 图片预览对话框 -->
    <el-dialog title="种植计划图片" :visible.sync="imageDialogVisible" width="800px" append-to-body>
      <div class="image-preview-container">
        <div v-for="(img, index) in previewImages" :key="index" class="image-item">
          <el-image
            :src="baseUrl + img"
            :preview-src-list="[baseUrl + img]"
            fit="cover"
            class="image-thumb"
          />
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listPlantPlan, getPlantPlan, delPlantPlan, addPlantPlan, updatePlantPlan } from "@/api/agriculture/plantPlan";
import { listLand } from "@/api/agriculture/land";
import { listGermplasm } from "@/api/agriculture/germplasm";
import ImageUpload from "@/components/ImageUpload";

export default {
  name: "PlantPlan",
  components: {
    ImageUpload
  },
  data() {
    return {
      baseUrl: process.env.VUE_APP_BASE_API,
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 种植计划表格数据
      plantPlanList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 地块选项
      landOptions: [],
      // 种质资源选项
      germplasmOptions: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        landName: null,
        germplasmId: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        landId: [
          { required: true, message: "请选择地块", trigger: "change" }
        ],
        plantVariety: [
          { required: true, message: "种植品种不能为空", trigger: "blur" }
        ],
        plantDensity: [
          { required: true, message: "种植密度不能为空", trigger: "blur" }
        ],
        rowSpacing: [
          { required: true, message: "种植垄距不能为空", trigger: "blur" }
        ],
        plantSpacing: [
          { required: true, message: "种植株距不能为空", trigger: "blur" }
        ]
      },
      // 图片预览
      imageDialogVisible: false,
      previewImages: []
    };
  },
  created() {
    this.getList();
    this.getLandList();
    this.getGermplasmList();
  },
  methods: {
    /** 查询地块列表 */
    getLandList() {
      listLand({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.landOptions = response.rows;
      });
    },
    /** 查询种质资源列表 */
    getGermplasmList() {
      listGermplasm({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.germplasmOptions = response.rows;
      });
    },
    /** 查询种植计划列表 */
    getList() {
      this.loading = true;
      listPlantPlan(this.queryParams).then(response => {
        this.plantPlanList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 取消按钮 */
    cancel() {
      this.open = false;
      this.reset();
    },
    /** 表单重置 */
    reset() {
      this.form = {
        planId: null,
        landId: null,
        landName: null,
        germplasmId: null,
        varietyName: null,
        plantMode: null,
        plantDensity: null,
        rowSpacing: null,
        plantSpacing: null,
        sowingDepth: null,
        dripDepth: null,
        baseFertilizer: null,
        oralFertilizer: null,
        plantImages: null,
        remark: null
      };
      this.resetForm("form");
    },
    /** 作物选择变更 */
    handleGermplasmChange(germplasmId) {
      const selectedGermplasm = this.germplasmOptions.find(item => item.germplasmId === germplasmId);
      if (selectedGermplasm) {
        this.form.varietyName = selectedGermplasm.cropName;
      }
    },
    /** 地块选择变更 */
    handleLandChange(landId) {
      const selectedLand = this.landOptions.find(item => item.landId === landId);
      if (selectedLand) {
        this.form.landName = selectedLand.landName;
      }
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.planId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加种植计划";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const planId = row.planId || this.ids;
      getPlantPlan(planId).then(response => {
        this.form = response.data;
        // 确保地块 ID 是数字类型
        if (this.form.landId) {
          this.form.landId = Number(this.form.landId);
        }
        this.open = true;
        this.title = "修改种植计划";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.planId != null) {
            updatePlantPlan(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addPlantPlan(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const planIds = row.planId || this.ids;
      this.$modal.confirm('是否确认删除种植计划编号为"' + planIds + '"的数据项？').then(() => {
        return delPlantPlan(planIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.$confirm('是否确认导出所有数据项？', '警告', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        return this.download('agriculture/plantPlan/export', {
          ...this.queryParams
        }, `plantPlan_${new Date().getTime()}.xlsx`);
      }).catch(() => {});
    },
    /** 查看图片 */
    handleViewImages(images) {
      if (!images) {
        this.$message.warning('暂无图片');
        return;
      }
      this.previewImages = images.split(',');
      this.imageDialogVisible = true;
    }
  }
};
</script>

<style lang="scss" scoped>
.image-preview-container {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  
  .image-item {
    width: 200px;
    height: 200px;
    
    .image-thumb {
      width: 100%;
      height: 100%;
      border-radius: 4px;
    }
  }
}
</style>
