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
        <el-form-item label="除草类型" prop="weedingType">
          <el-select
            v-model="queryParams.weedingType"
            placeholder="请选择除草类型"
            clearable
          >
            <el-option label="苗前除草" value="苗前除草" />
            <el-option label="苗后除草" value="苗后除草" />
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
            v-hasPermi="['agriculture:weeding:add']"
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
            v-hasPermi="['agriculture:weeding:edit']"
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
            v-hasPermi="['agriculture:weeding:remove']"
          >删除</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['agriculture:weeding:export']"
          >导出</el-button>
        </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>

      <el-table v-loading="loading" :data="weedingList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="除草 ID" align="center" prop="weedingId" />
        <el-table-column label="地块名称" align="center" prop="landName" />
        <el-table-column label="除草类型" align="center" prop="weedingType" width="100">
          <template slot-scope="scope">
            <el-tag size="small" :type="scope.row.weedingType === '苗前除草' ? 'success' : 'warning'">
              {{ scope.row.weedingType }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="作业日期" align="center" prop="startDate" width="180">
          <template slot-scope="scope">
            <span>{{ scope.row.startDate }} 至 {{ scope.row.endDate }}</span>
          </template>
        </el-table-column>
        <el-table-column label="农药代称" align="center" prop="pesticideName" />
        <el-table-column label="农药用量" align="center" prop="pesticideAmount" />
        <el-table-column label="是否二次稀释" align="center" prop="isDilution" width="100">
          <template slot-scope="scope">
            <el-tag size="small" :type="scope.row.isDilution === '0' ? 'success' : 'warning'">
              {{ scope.row.isDilution === '0' ? '否' : '是' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="喷药工具" align="center" prop="sprayTool" />
        <el-table-column label="用水量" align="center" prop="waterAmount" />
        <el-table-column label="作业机手" align="center" prop="operatorName" />
        <el-table-column label="除草照片" align="center" prop="weedingImages" width="100">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-picture-outline"
              @click="handleViewImages(scope.row.weedingImages)"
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
              v-hasPermi="['agriculture:weeding:edit']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['agriculture:weeding:remove']"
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

    <!-- 添加或修改除草作业对话框 -->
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
            <el-form-item label="除草类型" prop="weedingType">
              <el-radio-group v-model="form.weedingType">
                <el-radio label="苗前除草">苗前除草</el-radio>
                <el-radio label="苗后除草">苗后除草</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="开始日期" prop="startDate">
              <el-date-picker
                v-model="form.startDate"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="选择开始日期"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束日期" prop="endDate">
              <el-date-picker
                v-model="form.endDate"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="选择结束日期"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="农药选择" prop="materialId">
              <el-select
                v-model="form.materialId"
                placeholder="请选择农药"
                filterable
                style="width: 100%"
                @change="handleMaterialChange"
              >
                <el-option
                  v-for="item in materialOptions"
                  :key="item.materialId"
                  :label="item.materialName"
                  :value="item.materialId"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="农药总用量" prop="pesticideAmount">
              <el-input-number v-model="form.pesticideAmount" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">组或套</span>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="是否二次稀释" prop="isDilution">
              <el-radio-group v-model="form.isDilution">
                <el-radio label="0">否</el-radio>
                <el-radio label="1">是</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="喷药工具" prop="sprayTool">
              <el-input v-model="form.sprayTool" placeholder="请输入喷药工具（如：垄打药机）" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="总用水量" prop="waterAmount">
              <el-input-number v-model="form.waterAmount" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">斤/公顷</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="实际除草面积" prop="actualArea">
              <el-input-number v-model="form.actualArea" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">亩</span>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="作业机手" prop="operatorName">
              <el-input v-model="form.operatorName" placeholder="请输入作业机手" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="作业机手电话" prop="operatorPhone">
              <el-input v-model="form.operatorPhone" placeholder="请输入作业机手电话" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-form-item label="除草照片" prop="weedingImages">
              <image-upload v-model="form.weedingImages" :limit="5" />
              <div class="upload-tip" style="margin-top: 5px; color: #909399; font-size: 12px;">
                请上传除草作业照片（水印相机照片），最多 5 张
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
    <el-dialog title="除草照片" :visible.sync="imageDialogVisible" width="800px" append-to-body>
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
import { listWeeding, getWeeding, delWeeding, addWeeding, updateWeeding } from "@/api/agriculture/weeding";
import { listLand } from "@/api/agriculture/land";
import { listMaterialInfo } from "@/api/agriculture/materialInfo";
import ImageUpload from "@/components/ImageUpload";

export default {
  name: "Weeding",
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
      // 除草作业表格数据
      weedingList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 地块选项
      landOptions: [],
      // 农资选项（农药）
      materialOptions: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        landName: null,
        weedingType: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        landId: [
          { required: true, message: "请选择地块", trigger: "change" }
        ],
        weedingType: [
          { required: true, message: "请选择除草类型", trigger: "change" }
        ],
        materialId: [
          { required: true, message: "请选择农药", trigger: "change" }
        ],
        startDate: [
          { required: true, message: "请选择开始日期", trigger: "change" }
        ],
        endDate: [
          { required: true, message: "请选择结束日期", trigger: "change" }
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
    this.getMaterialList();
  },
  methods: {
    /** 查询地块列表 */
    getLandList() {
      listLand({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.landOptions = response.rows;
      });
    },
    /** 查询农资列表（农药） */
    getMaterialList() {
      listMaterialInfo({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.materialOptions = response.rows;
      });
    },
    /** 查询除草作业列表 */
    getList() {
      this.loading = true;
      listWeeding(this.queryParams).then(response => {
        this.weedingList = response.rows;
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
        weedingId: null,
        landId: null,
        landName: null,
        weedingType: null,
        startDate: null,
        endDate: null,
        materialId: null,
        pesticideName: null,
        pesticideAmount: null,
        isDilution: null,
        sprayTool: null,
        waterAmount: null,
        operatorName: null,
        operatorPhone: null,
        weedingImages: null,
        actualArea: null,
        remark: null
      };
      this.resetForm("form");
    },
    /** 地块选择变更 */
    handleLandChange(landId) {
      const selectedLand = this.landOptions.find(item => item.landId === landId);
      if (selectedLand) {
        this.form.landName = selectedLand.landName;
      }
    },
    /** 农药选择变更 */
    handleMaterialChange(materialId) {
      const selectedMaterial = this.materialOptions.find(item => item.materialId === materialId);
      if (selectedMaterial) {
        this.form.pesticideName = selectedMaterial.materialName;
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
      this.ids = selection.map(item => item.weedingId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加除草作业";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const weedingId = row.weedingId || this.ids;
      getWeeding(weedingId).then(response => {
        this.form = response.data;
        // 确保地块 ID 是数字类型
        if (this.form.landId) {
          this.form.landId = Number(this.form.landId);
        }
        // 确保农资 ID 是数字类型
        if (this.form.materialId) {
          this.form.materialId = Number(this.form.materialId);
        }
        this.open = true;
        this.title = "修改除草作业";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.weedingId != null) {
            updateWeeding(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addWeeding(this.form).then(response => {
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
      const weedingIds = row.weedingId || this.ids;
      this.$modal.confirm('是否确认删除除草作业编号为"' + weedingIds + '"的数据项？').then(() => {
        return delWeeding(weedingIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.$modal.confirm('即将导出所选择数据，是否继续？').then(() => {
        return exportWeeding(this.queryParams);
      }).then(() => {
        this.$modal.msgSuccess("导出成功");
      }).catch(() => {});
    },
    /** 查看图片 */
    handleViewImages(images) {
      if (!images) {
        this.$modal.msgWarning("暂无图片");
        return;
      }
      this.previewImages = images.split(',');
      this.imageDialogVisible = true;
    }
  }
};
</script>

<style scoped>
.image-preview-container {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 10px;
}

.image-item {
  width: 100%;
  height: 200px;
  overflow: hidden;
  border-radius: 4px;
}

.image-thumb {
  width: 100%;
  height: 100%;
  object-fit: cover;
  cursor: pointer;
  transition: transform 0.3s;
}

.image-thumb:hover {
  transform: scale(1.05);
}
</style>
