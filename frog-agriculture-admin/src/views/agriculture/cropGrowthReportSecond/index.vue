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
            v-hasPermi="['agriculture:cropGrowthReportSecond:add']"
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
            v-hasPermi="['agriculture:cropGrowthReportSecond:edit']"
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
            v-hasPermi="['agriculture:cropGrowthReportSecond:remove']"
          >删除</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['agriculture:cropGrowthReportSecond:export']"
          >导出</el-button>
        </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>

      <el-table v-loading="loading" :data="cropGrowthReportSecondList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="报告 ID" align="center" prop="reportSecondId" width="100" />
        <el-table-column label="地块名称" align="center" prop="landName" width="150" />
        <el-table-column label="病虫害情况" align="center" prop="pestDisease" width="120" />
        <el-table-column label="草情" align="center" prop="weedCondition" width="100" />
        <el-table-column label="苗情" align="center" prop="seedlingGrowth" width="100" />
        <el-table-column label="肥效" align="center" prop="fertilizerEffect" width="100" />
        <el-table-column label="灾害情况" align="center" prop="naturalDisaster" width="120" />
        <el-table-column label="估产" align="center" prop="yieldEstimate" width="100" />
        <el-table-column label="调查人" align="center" prop="surveyor" width="100" />
        <el-table-column label="调查日期" align="center" prop="surveyDate" width="120" />
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="180">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['agriculture:cropGrowthReportSecond:edit']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['agriculture:cropGrowthReportSecond:remove']"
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

    <!-- 添加或修改第二次田间作物生长报告对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="1000px" append-to-body>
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
          <el-col :span="24">
            <el-divider content-position="left">病虫害情况</el-divider>
            <el-input
              v-model="form.pestDisease"
              type="textarea"
              placeholder="请输入病虫害情况"
              :rows="2"
            />
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="病虫害照片" prop="pestDiseaseImages">
              <image-upload v-model="form.pestDiseaseImages" :limit="9" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-divider content-position="left">草情</el-divider>
            <el-input
              v-model="form.weedCondition"
              type="textarea"
              placeholder="请输入草情"
              :rows="2"
            />
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="草情照片" prop="weedImages">
              <image-upload v-model="form.weedImages" :limit="9" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-divider content-position="left">苗情</el-divider>
            <el-input
              v-model="form.seedlingGrowth"
              type="textarea"
              placeholder="请输入苗情"
              :rows="2"
            />
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="苗情照片" prop="seedlingImages">
              <image-upload v-model="form.seedlingImages" :limit="9" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-divider content-position="left">肥效</el-divider>
            <el-input
              v-model="form.fertilizerEffect"
              type="textarea"
              placeholder="请输入肥效情况"
              :rows="2"
            />
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="24">
            <el-form-item label="肥效照片" prop="fertilizerImages">
              <image-upload v-model="form.fertilizerImages" :limit="9" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="自然灾害" prop="naturalDisaster">
              <el-input
                v-model="form.naturalDisaster"
                type="textarea"
                placeholder="请输入自然灾害情况"
                :rows="2"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="估产" prop="yieldEstimate">
              <el-input
                v-model="form.yieldEstimate"
                placeholder="请输入估产"
              />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="减产百分比" prop="yieldReducePercent">
              <el-input-number
                v-model="form.yieldReducePercent"
                :min="0"
                :max="100"
                :precision="2"
                :step="0.1"
                style="width: 100%"
              />
              <span style="margin-left: 10px;">%</span>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="调查日期" prop="surveyDate">
              <el-date-picker
                v-model="form.surveyDate"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="选择调查日期"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-form-item label="调查人" prop="surveyor">
              <el-input v-model="form.surveyor" placeholder="请输入调查人" />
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
  </div>
</template>

<script>
import { listCropGrowthReportSecond, getCropGrowthReportSecond, delCropGrowthReportSecond, addCropGrowthReportSecond, updateCropGrowthReportSecond } from "@/api/agriculture/cropGrowthReportSecond";
import { listLand } from "@/api/agriculture/land";
import ImageUpload from "@/components/ImageUpload";

export default {
  name: "CropGrowthReportSecond",
  components: {
    ImageUpload
  },
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      cropGrowthReportSecondList: [],
      landOptions: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        landName: undefined
      },
      form: {},
      rules: {
        landId: [
          { required: true, message: "请选择地块", trigger: "change" }
        ],
        surveyor: [
          { required: true, message: "请输入调查人", trigger: "blur" }
        ],
        surveyDate: [
          { required: true, message: "请选择调查日期", trigger: "change" }
        ]
      }
    };
  },
  created() {
    this.getList();
    this.getLandOptions();
  },
  methods: {
    getList() {
      this.loading = true;
      listCropGrowthReportSecond(this.queryParams).then(response => {
        this.cropGrowthReportSecondList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    getLandOptions() {
      listLand({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.landOptions = response.rows;
      });
    },
    cancel() {
      this.open = false;
      this.reset();
    },
    reset() {
      this.form = {
        reportSecondId: undefined,
        landId: undefined,
        landName: undefined,
        pestDisease: undefined,
        pestDiseaseImages: undefined,
        weedCondition: undefined,
        weedImages: undefined,
        seedlingGrowth: undefined,
        seedlingImages: undefined,
        fertilizerEffect: undefined,
        fertilizerImages: undefined,
        naturalDisaster: undefined,
        yieldEstimate: undefined,
        yieldReducePercent: undefined,
        surveyor: undefined,
        surveyDate: undefined,
        remark: undefined
      };
      this.resetForm("form");
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.reportSecondId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加第二次田间作物生长报告";
    },
    handleUpdate(row) {
      this.reset();
      const reportSecondId = row.reportSecondId || this.ids[0];
      getCropGrowthReportSecond(reportSecondId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改第二次田间作物生长报告";
      });
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.reportSecondId != null) {
            updateCropGrowthReportSecond(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCropGrowthReportSecond(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    handleDelete(row) {
      const reportSecondIds = row.reportSecondId || this.ids;
      this.$modal.confirm('是否确认删除第二次生长报告编号为"' + reportSecondIds + '"的数据项？').then(function() {
        return delCropGrowthReportSecond(reportSecondIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    handleExport() {
      this.$modal.confirm('是否确认导出所有第二次生长报告数据项？').then(() => {
        this.download('/agriculture/cropGrowthReportSecond/export', {
          ...this.queryParams
        }, `cropGrowthReportSecond_${new Date().getTime()}.xlsx`);
      });
    },
    handleLandChange(landId) {
      const selectedLand = this.landOptions.find(item => item.landId === landId);
      if (selectedLand) {
        this.form.landName = selectedLand.landName;
      }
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
