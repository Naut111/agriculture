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
            v-hasPermi="['agriculture:aerialSpray:add']"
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
            v-hasPermi="['agriculture:aerialSpray:edit']"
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
            v-hasPermi="['agriculture:aerialSpray:remove']"
          >删除</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['agriculture:aerialSpray:export']"
          >导出</el-button>
        </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>

      <el-table v-loading="loading" :data="aerialSprayList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="飞防作业 ID" align="center" prop="aerialSprayId" />
        <el-table-column label="地块名称" align="center" prop="landName" />
        <el-table-column label="第几次飞防" align="center" prop="sprayTimes" width="100" />
        <el-table-column label="作业日期" align="center" prop="operationDateStart" width="180">
          <template slot-scope="scope">
            <span>{{ scope.row.operationDateStart }} 至 {{ scope.row.operationDateEnd }}</span>
          </template>
        </el-table-column>
        <el-table-column label="农药代称" align="center" prop="pesticideName" />
        <el-table-column label="农药总用量" align="center" prop="pesticideAmount" />
        <el-table-column label="是否二次稀释" align="center" prop="isDilution" width="100">
          <template slot-scope="scope">
            <el-tag size="small" :type="scope.row.isDilution === '0' ? 'success' : 'warning'">
              {{ scope.row.isDilution === '0' ? '否' : '是' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="喷施工具" align="center" prop="sprayTool" />
        <el-table-column label="公顷用水量" align="center" prop="waterAmount" />
        <el-table-column label="作业机手" align="center" prop="operatorName" />
        <el-table-column label="机手电话" align="center" prop="operatorPhone" />
        <el-table-column label="监管人员" align="center" prop="supervisorName" />
        <el-table-column label="实际作业面积" align="center" prop="actualArea" />
        <el-table-column label="二次稀释照片" align="center" prop="dilutionImages" width="100">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-picture-outline"
              @click="handleViewImages(scope.row.dilutionImages)"
            >查看</el-button>
          </template>
        </el-table-column>
        <el-table-column label="飞防照片" align="center" prop="sprayImages" width="100">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-picture-outline"
              @click="handleViewImages(scope.row.sprayImages)"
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
              v-hasPermi="['agriculture:aerialSpray:edit']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['agriculture:aerialSpray:remove']"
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

    <!-- 添加或修改飞防作业对话框 -->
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
            <el-form-item label="第几次飞防" prop="sprayTimes">
              <el-input-number
                v-model="form.sprayTimes"
                :min="1"
                :max="10"
                :step="1"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="开始日期" prop="operationDateStart">
              <el-date-picker
                v-model="form.operationDateStart"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="选择开始日期"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束日期" prop="operationDateEnd">
              <el-date-picker
                v-model="form.operationDateEnd"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="选择结束日期"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-form-item label="农药选择" prop="materialId">
              <el-select
                v-model="form.materialId"
                placeholder="请选择农资（农药）"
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
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="农药总用量 (组或套)" prop="pesticideAmount">
              <el-input-number
                v-model="form.pesticideAmount"
                :min="0"
                :precision="2"
                :step="0.1"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否二次稀释" prop="isDilution">
              <el-radio-group v-model="form.isDilution">
                <el-radio label="0">否</el-radio>
                <el-radio label="1">是</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row v-if="form.isDilution === '1'">
          <el-col :span="24">
            <el-form-item label="二次稀释照片" prop="dilutionImages">
              <image-upload v-model="form.dilutionImages" :limit="9" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="喷施工具" prop="sprayTool">
              <el-input v-model="form.sprayTool" placeholder="请输入无人机型号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="公顷用水量 (斤/公顷)" prop="waterAmount">
              <el-input-number
                v-model="form.waterAmount"
                :min="0"
                :precision="2"
                :step="0.1"
                style="width: 100%"
              />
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
            <el-form-item label="机手电话" prop="operatorPhone">
              <el-input v-model="form.operatorPhone" placeholder="请输入机手电话" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="监管人员" prop="supervisorName">
              <el-input v-model="form.supervisorName" placeholder="请输入监管人员" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="实际作业面积 (亩)" prop="actualArea">
              <el-input-number
                v-model="form.actualArea"
                :min="0"
                :precision="2"
                :step="0.1"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-form-item label="飞防照片" prop="sprayImages">
              <image-upload v-model="form.sprayImages" :limit="9" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input
                v-model="form.remark"
                type="textarea"
                placeholder="请输入备注"
                :rows="3"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 图片查看对话框 -->
    <el-dialog title="图片查看" :visible.sync="imageDialogOpen" width="800px" append-to-body>
      <div v-if="currentImages && currentImages.length > 0" style="text-align: center;">
        <el-carousel :interval="4000" type="card" height="500px">
          <el-carousel-item v-for="(image, index) in currentImages" :key="index">
            <img :src="getImageUrl(image)" style="max-width: 100%; max-height: 100%; object-fit: contain;" />
          </el-carousel-item>
        </el-carousel>
      </div>
      <div v-else style="text-align: center; padding: 50px;">
        <p>暂无图片</p>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listAerialSpray, getAerialSpray, delAerialSpray, addAerialSpray, updateAerialSpray } from "@/api/agriculture/aerialSpray";
import { listLand } from "@/api/agriculture/land";
import { listMaterialInfo } from "@/api/agriculture/materialInfo";
import ImageUpload from "@/components/ImageUpload";

export default {
  name: "AerialSpray",
  components: {
    ImageUpload
  },
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条
      showSearch: true,
      // 总条数
      total: 0,
      // 飞防作业表格数据
      aerialSprayList: [],
      // 地块列表
      landOptions: [],
      // 农资列表
      materialOptions: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 图片查看对话框
      imageDialogOpen: false,
      // 当前查看的图片数组
      currentImages: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        landName: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        landId: [
          { required: true, message: "请选择地块", trigger: "change" }
        ],
        sprayTimes: [
          { required: true, message: "请输入第几次飞防", trigger: "blur" }
        ],
        operationDateStart: [
          { required: true, message: "请选择开始日期", trigger: "change" }
        ],
        operationDateEnd: [
          { required: true, message: "请选择结束日期", trigger: "change" }
        ],
        materialId: [
          { required: true, message: "请选择农资（农药）", trigger: "change" }
        ],
        pesticideAmount: [
          { required: true, message: "请输入农药总用量", trigger: "blur" }
        ],
        waterAmount: [
          { required: true, message: "请输入公顷用水量", trigger: "blur" }
        ],
        operatorName: [
          { required: true, message: "请输入作业机手", trigger: "blur" }
        ],
        operatorPhone: [
          { required: true, message: "请输入机手电话", trigger: "blur" }
        ],
        supervisorName: [
          { required: true, message: "请输入监管人员", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
    this.getLandOptions();
    this.getMaterialOptions();
  },
  methods: {
    /** 查询飞防作业列表 */
    getList() {
      this.loading = true;
      listAerialSpray(this.queryParams).then(response => {
        this.aerialSprayList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 查询地块列表 */
    getLandOptions() {
      listLand({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.landOptions = response.rows;
      });
    },
    /** 查询农资列表 */
    getMaterialOptions() {
      listMaterialInfo({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.materialOptions = response.rows;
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
        aerialSprayId: undefined,
        landId: undefined,
        landName: undefined,
        sprayTimes: undefined,
        operationDateStart: undefined,
        operationDateEnd: undefined,
        materialId: undefined,
        pesticideName: undefined,
        pesticideAmount: undefined,
        isDilution: '0',
        dilutionImages: undefined,
        sprayTool: '无人机',
        waterAmount: undefined,
        operatorName: undefined,
        operatorPhone: undefined,
        supervisorName: undefined,
        sprayImages: undefined,
        actualArea: undefined,
        remark: undefined
      };
      this.resetForm("form");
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
      this.ids = selection.map(item => item.aerialSprayId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加飞防作业";
      this.form.sprayTool = '';
      this.form.isDilution = '0';
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const aerialSprayId = row.aerialSprayId || this.ids[0];
      getAerialSpray(aerialSprayId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改飞防作业";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.aerialSprayId != null) {
            updateAerialSpray(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addAerialSpray(this.form).then(response => {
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
      const aerialSprayIds = row.aerialSprayId || this.ids;
      this.$modal.confirm('是否确认删除飞防作业编号为"' + aerialSprayIds + '"的数据项？').then(function() {
        return delAerialSpray(aerialSprayIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.$modal.confirm('是否确认导出所有飞防作业数据项？').then(() => {
        this.download('/agriculture/aerialSpray/export', {
          ...this.queryParams
        }, `aerialSpray_${new Date().getTime()}.xlsx`);
      });
    },
    /** 地块选择后处理 */
    handleLandChange(landId) {
      const selectedLand = this.landOptions.find(item => item.landId === landId);
      if (selectedLand) {
        this.form.landName = selectedLand.landName;
      }
    },
    /** 农资选择后处理 */
    handleMaterialChange(materialId) {
      const selectedMaterial = this.materialOptions.find(item => item.materialId === materialId);
      if (selectedMaterial) {
        this.form.pesticideName = selectedMaterial.materialName;
      }
    },
    /** 查看图片 */
    handleViewImages(images) {
      if (!images) {
        this.$modal.msgWarning("暂无图片");
        return;
      }
      this.currentImages = images.split(',');
      this.imageDialogOpen = true;
    },
    /** 获取完整图片 URL */
    getImageUrl(imagePath) {
      if (!imagePath) return '';
      // 如果已经是完整 URL，直接返回
      if (imagePath.startsWith('http://') || imagePath.startsWith('https://')) {
        return imagePath;
      }
      // 否则添加文件访问前缀
      return process.env.VUE_APP_BASE_API + imagePath;
    }
  }
};
</script>

<style scoped>
::v-deep .el-dialog__body {
  max-height: 70vh;
  overflow-y: auto;
}
</style>
