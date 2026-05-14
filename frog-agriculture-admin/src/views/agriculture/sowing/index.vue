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
        <el-form-item label="农机名称" prop="machineName">
          <el-input
            v-model="queryParams.machineName"
            placeholder="请输入农机名称"
            clearable
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>
        <el-form-item label="播种机类型" prop="machineType">
          <el-select
            v-model="queryParams.machineType"
            placeholder="请选择播种机类型"
            clearable
          >
            <el-option label="垄上" value="垄上" />
            <el-option label="轻免" value="轻免" />
            <el-option label="重免" value="重免" />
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
            v-hasPermi="['agriculture:sowing:add']"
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
            v-hasPermi="['agriculture:sowing:edit']"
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
            v-hasPermi="['agriculture:sowing:remove']"
          >删除</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['agriculture:sowing:export']"
          >导出</el-button>
        </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>

      <el-table v-loading="loading" :data="sowingList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="播种 ID" align="center" prop="sowingId" />
        <el-table-column label="地块名称" align="center" prop="landName" />
        <el-table-column label="农机名称" align="center" prop="machineName" />
        <el-table-column label="播种机类型" align="center" prop="machineType">
          <template slot-scope="scope">
            <el-tag size="small" :type="getMachineTypeTag(scope.row.machineType)">
              {{ scope.row.machineType }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="播种机编号" align="center" prop="machineNumber" />
        <el-table-column label="播种时间" align="center" prop="sowingStartDate" width="180">
          <template slot-scope="scope">
            <span>{{ scope.row.sowingStartDate }} 至 {{ scope.row.sowingEndDate }}</span>
          </template>
        </el-table-column>
        <el-table-column label="机手" align="center" prop="operatorName" />
        <el-table-column label="机手电话" align="center" prop="operatorPhone" />
        <el-table-column label="试电试水试井" align="center" prop="testStatus">
          <template slot-scope="scope">
            <el-tag size="small" :type="getTestStatusTag(scope.row.testStatus)">
              {{ scope.row.testStatus }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="监管人" align="center" prop="supervisorName" />
        <el-table-column label="播种照片" align="center" prop="sowingImages" width="100">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-picture-outline"
              @click="handleViewImages(scope.row.sowingImages)"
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
              v-hasPermi="['agriculture:sowing:edit']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['agriculture:sowing:remove']"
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

    <!-- 添加或修改播种信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="900px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="140px">
        <el-row>
          <el-col :span="12">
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
          <el-col :span="12">
            <el-form-item label="选择农机" prop="machineId">
              <el-select
                v-model="form.machineId"
                placeholder="请选择农机"
                filterable
                style="width: 100%"
                @change="handleMachineChange"
              >
                <el-option
                  v-for="item in machineOptions"
                  :key="item.machineId"
                  :label="item.machineName"
                  :value="item.machineId"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="预计播种开始日期" prop="sowingStartDate">
              <el-date-picker
                v-model="form.sowingStartDate"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="选择开始日期"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预计播种结束日期" prop="sowingEndDate">
              <el-date-picker
                v-model="form.sowingEndDate"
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
            <el-form-item label="播种机类型" prop="machineType">
              <el-radio-group v-model="form.machineType">
                <el-radio label="垄上">垄上</el-radio>
                <el-radio label="轻免">轻免</el-radio>
                <el-radio label="重免">重免</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="播种机编号" prop="machineNumber">
              <el-input v-model="form.machineNumber" placeholder="请输入播种机编号" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="播种机手姓名" prop="operatorName">
              <el-input v-model="form.operatorName" placeholder="请输入播种机手姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="播种机手电话" prop="operatorPhone">
              <el-input v-model="form.operatorPhone" placeholder="请输入播种机手电话" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="试电试水试井" prop="testStatus">
              <el-radio-group v-model="form.testStatus">
                <el-radio label="正常">正常</el-radio>
                <el-radio label="需要维修">需要维修</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="播种监管人" prop="supervisorName">
              <el-input v-model="form.supervisorName" placeholder="请输入播种监管人" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-form-item label="播种照片" prop="sowingImages">
              <image-upload v-model="form.sowingImages" :limit="5" />
              <div class="upload-tip" style="margin-top: 5px; color: #909399; font-size: 12px;">
                请上传播种照片，最多 5 张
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
    <el-dialog title="播种照片" :visible.sync="imageDialogVisible" width="800px" append-to-body>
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
import { listSowing, getSowing, delSowing, addSowing, updateSowing } from "@/api/agriculture/sowing";
import { listLand } from "@/api/agriculture/land";
import { listMachineInfo } from "@/api/agriculture/machineInfo";
import ImageUpload from "@/components/ImageUpload";

export default {
  name: "Sowing",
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
      // 播种信息表格数据
      sowingList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 地块选项
      landOptions: [],
      // 农机选项
      machineOptions: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        landName: null,
        machineName: null,
        machineType: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        landId: [
          { required: true, message: "请选择地块", trigger: "change" }
        ],
        machineId: [
          { required: true, message: "请选择农机", trigger: "change" }
        ],
        sowingStartDate: [
          { required: true, message: "开始日期不能为空", trigger: "change" }
        ],
        sowingEndDate: [
          { required: true, message: "结束日期不能为空", trigger: "change" }
        ],
        machineType: [
          { required: true, message: "播种机类型不能为空", trigger: "change" }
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
    this.getMachineList();
  },
  methods: {
    /** 查询地块列表 */
    getLandList() {
      listLand({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.landOptions = response.rows;
      });
    },
    /** 查询农机列表 */
    getMachineList() {
      listMachineInfo({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.machineOptions = response.rows;
      });
    },
    /** 查询播种信息列表 */
    getList() {
      this.loading = true;
      listSowing(this.queryParams).then(response => {
        this.sowingList = response.rows;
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
        sowingId: null,
        landId: null,
        landName: null,
        machineId: null,
        machineName: null,
        sowingStartDate: null,
        sowingEndDate: null,
        machineType: null,
        machineNumber: null,
        operatorName: null,
        operatorPhone: null,
        testStatus: null,
        supervisorName: null,
        sowingImages: null,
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
    /** 农机选择变更 */
    handleMachineChange(machineId) {
      const selectedMachine = this.machineOptions.find(item => item.machineId === machineId);
      if (selectedMachine) {
        this.form.machineName = selectedMachine.machineName;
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
      this.ids = selection.map(item => item.sowingId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加播种信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const sowingId = row.sowingId || this.ids;
      getSowing(sowingId).then(response => {
        this.form = response.data;
        // 确保 ID 是数字类型
        if (this.form.landId) {
          this.form.landId = Number(this.form.landId);
        }
        if (this.form.machineId) {
          this.form.machineId = Number(this.form.machineId);
        }
        this.open = true;
        this.title = "修改播种信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.sowingId != null) {
            updateSowing(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addSowing(this.form).then(response => {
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
      const sowingIds = row.sowingId || this.ids;
      this.$modal.confirm('是否确认删除播种信息编号为"' + sowingIds + '"的数据项？').then(() => {
        return delSowing(sowingIds);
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
        return this.download('agriculture/sowing/export', {
          ...this.queryParams
        }, `sowing_${new Date().getTime()}.xlsx`);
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
    },
    /** 获取播种机类型标签类型 */
    getMachineTypeTag(type) {
      const tagMap = {
        '垄上': 'warning',
        '轻免': 'success',
        '重免': 'primary'
      };
      return tagMap[type] || '';
    },
    /** 获取试电试水试井状态标签类型 */
    getTestStatusTag(status) {
      const tagMap = {
        '正常': 'success',
        '需要维修': 'danger'
      };
      return tagMap[status] || '';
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
