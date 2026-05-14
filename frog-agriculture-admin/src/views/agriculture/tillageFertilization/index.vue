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
            v-hasPermi="['agriculture:tillageFertilization:add']"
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
            v-hasPermi="['agriculture:tillageFertilization:edit']"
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
            v-hasPermi="['agriculture:tillageFertilization:remove']"
          >删除</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['agriculture:tillageFertilization:export']"
          >导出</el-button>
        </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>

      <el-table v-loading="loading" :data="tillageFertilizationList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="中耕追肥 ID" align="center" prop="tillageFertilizationId" />
        <el-table-column label="地块名称" align="center" prop="landName" />
        <el-table-column label="作业日期" align="center" prop="operationDateStart" width="180">
          <template slot-scope="scope">
            <span>{{ scope.row.operationDateStart }} 至 {{ scope.row.operationDateEnd }}</span>
          </template>
        </el-table-column>
        <el-table-column label="中耕深度 (cm)" align="center" prop="tillageDepth" />
        <el-table-column label="中耕深度实际 (cm)" align="center" prop="tillageDepthActual" />
        <el-table-column label="追肥深度 (cm)" align="center" prop="fertilizationDepth" />
        <el-table-column label="追肥深度实际 (cm)" align="center" prop="fertilizationDepthActual" />
        <el-table-column label="用肥量 (斤)" align="center" prop="fertilizerAmount" />
        <el-table-column label="是否压苗豁苗" align="center" prop="isCompacting" width="120">
          <template slot-scope="scope">
            <el-tag size="small" :type="scope.row.isCompacting === '0' ? 'success' : 'warning'">
              {{ scope.row.isCompacting === '0' ? '否' : '是' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="作业机手" align="center" prop="operatorName" />
        <el-table-column label="机手电话" align="center" prop="operatorPhone" />
        <el-table-column label="监管人员" align="center" prop="supervisorName" />
        <el-table-column label="中耕照片" align="center" prop="tillageImages" width="100">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-picture-outline"
              @click="viewImages(scope.row.tillageImages)"
            >查看</el-button>
          </template>
        </el-table-column>
        <el-table-column label="追肥照片" align="center" prop="fertilizationImages" width="100">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-picture-outline"
              @click="viewImages(scope.row.fertilizationImages)"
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
              v-hasPermi="['agriculture:tillageFertilization:edit']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['agriculture:tillageFertilization:remove']"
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

    <!-- 添加或修改中耕追肥对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row>
          <el-col :span="24">
            <el-form-item label="地块选择" prop="landId">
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
            <el-form-item label="作业日期开始" prop="operationDateStart">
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
            <el-form-item label="作业日期结束" prop="operationDateEnd">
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
        
        <el-divider content-position="left">中耕作业</el-divider>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="中耕深度标准" prop="tillageDepth">
              <el-input-number v-model="form.tillageDepth" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">cm（标准：18-20cm）</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="中耕深度实际" prop="tillageDepthActual">
              <el-input-number v-model="form.tillageDepthActual" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">cm</span>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-form-item label="中耕照片" prop="tillageImages">
              <image-upload v-model="form.tillageImages" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-divider content-position="left">追肥作业</el-divider>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="追肥深度标准" prop="fertilizationDepth">
              <el-input-number v-model="form.fertilizationDepth" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">cm（标准：12-15cm）</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="追肥深度实际" prop="fertilizationDepthActual">
              <el-input-number v-model="form.fertilizationDepthActual" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">cm</span>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="用肥量" prop="fertilizerAmount">
              <el-input-number v-model="form.fertilizerAmount" :min="0" :precision="2" style="width: 100%" />
              <span style="margin-left: 10px;">斤（地块总用肥量）</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="是否压苗豁苗" prop="isCompacting">
              <el-radio-group v-model="form.isCompacting">
                <el-radio label="0">否</el-radio>
                <el-radio label="1">是</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row v-if="form.isCompacting === '1'">
          <el-col :span="24">
            <el-form-item label="压苗豁苗照片" prop="compactingImages">
              <image-upload v-model="form.compactingImages" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-form-item label="追肥照片" prop="fertilizationImages">
              <image-upload v-model="form.fertilizationImages" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-divider content-position="left">人员信息</el-divider>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="作业机手" prop="operatorName">
              <el-input v-model="form.operatorName" placeholder="请输入作业机手姓名" />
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
              <el-input v-model="form.supervisorName" placeholder="请输入监管人员姓名" />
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
    <el-dialog title="图片预览" :visible.sync="imageDialogVisible" width="800px" append-to-body>
      <div style="text-align: center">
        <img v-for="(img, index) in previewImages" :key="index" :src="baseUrl + img" style="max-width: 100%; margin: 10px 0;" />
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="imageDialogVisible = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listTillageFertilization, getTillageFertilization, delTillageFertilization, addTillageFertilization, updateTillageFertilization } from "@/api/agriculture/tillageFertilization";
import { listLand } from "@/api/agriculture/land";
import ImageUpload from "@/components/ImageUpload";

export default {
  name: "TillageFertilization",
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
      // 中耕追肥表格数据
      tillageFertilizationList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 地块选项
      landOptions: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        landName: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        landId: [
          { required: true, message: "请选择地块", trigger: "change" }
        ],
        operationDateStart: [
          { required: true, message: "请选择作业日期开始", trigger: "change" }
        ],
        operationDateEnd: [
          { required: true, message: "请选择作业日期结束", trigger: "change" }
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
  },
  methods: {
    /** 查询地块列表 */
    getLandList() {
      listLand({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.landOptions = response.rows;
      });
    },
    /** 查询中耕追肥列表 */
    getList() {
      this.loading = true;
      listTillageFertilization(this.queryParams).then(response => {
        this.tillageFertilizationList = response.rows;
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
        tillageFertilizationId: null,
        landId: null,
        landName: null,
        operationDateStart: null,
        operationDateEnd: null,
        tillageDepth: null,
        tillageDepthActual: null,
        fertilizationDepth: null,
        fertilizationDepthActual: null,
        fertilizerAmount: null,
        isCompacting: '0',
        compactingImages: null,
        operatorName: null,
        operatorPhone: null,
        supervisorName: null,
        tillageImages: null,
        fertilizationImages: null,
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
      this.ids = selection.map(item => item.tillageFertilizationId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加中耕追肥";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const tillageFertilizationId = row.tillageFertilizationId || this.ids;
      getTillageFertilization(tillageFertilizationId).then(response => {
        this.form = response.data;
        // 确保地块 ID 是数字类型
        if (this.form.landId) {
          this.form.landId = Number(this.form.landId);
        }
        this.open = true;
        this.title = "修改中耕追肥";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.tillageFertilizationId != null) {
            updateTillageFertilization(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTillageFertilization(this.form).then(response => {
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
      const tillageFertilizationIds = row.tillageFertilizationId || this.ids;
      this.$modal.confirm('是否确认删除中耕追肥编号为"' + tillageFertilizationIds + '"的数据项？').then(() => {
        return delTillageFertilization(tillageFertilizationIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.$modal.confirm('即将导出所选择数据，是否继续？').then(() => {
        return this.download('agriculture/tillageFertilization/export', {
          ...this.queryParams
        }, `tillageFertilization_${new Date().getTime()}.xlsx`);
      }).then(() => {
        this.$modal.msgSuccess("导出成功");
      }).catch(() => {});
    },
    /** 查看图片 */
    viewImages(images) {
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
</style>
