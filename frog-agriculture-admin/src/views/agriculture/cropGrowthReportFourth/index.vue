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
            v-hasPermi="['agriculture:cropGrowthReportFourth:add']"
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
            v-hasPermi="['agriculture:cropGrowthReportFourth:edit']"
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
            v-hasPermi="['agriculture:cropGrowthReportFourth:remove']"
          >删除</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['agriculture:cropGrowthReportFourth:export']"
          >导出</el-button>
        </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>

      <el-table v-loading="loading" :data="cropGrowthReportFourthList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="报告 ID" align="center" prop="reportFourthId" width="100" />
        <el-table-column label="地块名称" align="center" prop="landName" width="150" />
        <el-table-column label="成熟度" align="center" prop="maturity" width="100" />
        <el-table-column label="灾害名称" align="center" prop="naturalDisasterName" width="120" />
        <el-table-column label="灾害面积" align="center" prop="naturalDisasterArea" width="100" />
        <el-table-column label="病害名称" align="center" prop="diseaseName" width="120" />
        <el-table-column label="病害面积" align="center" prop="diseaseArea" width="100" />
        <el-table-column label="虫害名称" align="center" prop="pestName" width="120" />
        <el-table-column label="虫害面积" align="center" prop="pestArea" width="100" />
        <el-table-column label="估产" align="center" prop="yieldEstimate" width="100" />
        <el-table-column label="减产百分比" align="center" prop="yieldReducePercent" width="100">
          <template slot-scope="scope">
            <span>{{ scope.row.yieldReducePercent }}%</span>
          </template>
        </el-table-column>
        <el-table-column label="调查人" align="center" prop="surveyor" width="100" />
        <el-table-column label="调查日期" align="center" prop="surveyDate" width="120" />
        <el-table-column label="照片" align="center" prop="images" width="80">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-picture-outline"
              @click="handleViewImages(scope.row.images)"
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
              v-hasPermi="['agriculture:cropGrowthReportFourth:edit']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['agriculture:cropGrowthReportFourth:remove']"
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

    <!-- 添加或修改第四次田间作物生长报告对话框 -->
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
          <el-col :span="12">
            <el-form-item label="成熟度" prop="maturity">
              <el-select v-model="form.maturity" style="width: 100%">
                <el-option label="未成熟" value="未成熟" />
                <el-option label="半成熟" value="半成熟" />
                <el-option label="成熟" value="成熟" />
                <el-option label="完熟" value="完熟" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="估产" prop="yieldEstimate">
              <el-input
                v-model="form.yieldEstimate"
                placeholder="请输入估产"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-divider content-position="left">灾害情况</el-divider>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="灾害名称" prop="naturalDisasterName">
              <el-input
                v-model="form.naturalDisasterName"
                placeholder="请输入灾害名称"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="灾害面积 (亩)" prop="naturalDisasterArea">
              <el-input-number
                v-model="form.naturalDisasterArea"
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
            <el-divider content-position="left">病害情况</el-divider>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="病害名称" prop="diseaseName">
              <el-input
                v-model="form.diseaseName"
                placeholder="请输入病害名称"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="病害面积 (亩)" prop="diseaseArea">
              <el-input-number
                v-model="form.diseaseArea"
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
            <el-divider content-position="left">虫害情况</el-divider>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="虫害名称" prop="pestName">
              <el-input
                v-model="form.pestName"
                placeholder="请输入虫害名称"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="虫害面积 (亩)" prop="pestArea">
              <el-input-number
                v-model="form.pestArea"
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
            <el-form-item label="照片" prop="images">
              <image-upload v-model="form.images" :limit="9" />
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
import { listCropGrowthReportFourth, getCropGrowthReportFourth, delCropGrowthReportFourth, addCropGrowthReportFourth, updateCropGrowthReportFourth } from "@/api/agriculture/cropGrowthReportFourth";
import { listLand } from "@/api/agriculture/land";
import ImageUpload from "@/components/ImageUpload";

export default {
  name: "CropGrowthReportFourth",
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
      cropGrowthReportFourthList: [],
      landOptions: [],
      title: "",
      open: false,
      imageDialogOpen: false,
      currentImages: [],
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
        maturity: [
          { required: true, message: "请选择成熟度", trigger: "change" }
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
      listCropGrowthReportFourth(this.queryParams).then(response => {
        this.cropGrowthReportFourthList = response.rows;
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
        reportFourthId: undefined,
        landId: undefined,
        landName: undefined,
        maturity: undefined,
        naturalDisasterName: undefined,
        naturalDisasterArea: undefined,
        diseaseName: undefined,
        diseaseArea: undefined,
        pestName: undefined,
        pestArea: undefined,
        yieldEstimate: undefined,
        yieldReducePercent: undefined,
        surveyor: undefined,
        surveyDate: undefined,
        remark: undefined,
        images: undefined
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
      this.ids = selection.map(item => item.reportFourthId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加第四次田间作物生长报告";
    },
    handleUpdate(row) {
      this.reset();
      const reportFourthId = row.reportFourthId || this.ids[0];
      getCropGrowthReportFourth(reportFourthId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改第四次田间作物生长报告";
      });
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.reportFourthId != null) {
            updateCropGrowthReportFourth(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCropGrowthReportFourth(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    handleDelete(row) {
      const reportFourthIds = row.reportFourthId || this.ids;
      this.$modal.confirm('是否确认删除第四次生长报告编号为"' + reportFourthIds + '"的数据项？').then(function() {
        return delCropGrowthReportFourth(reportFourthIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    handleExport() {
      this.$modal.confirm('是否确认导出所有第四次生长报告数据项？').then(() => {
        this.download('/agriculture/cropGrowthReportFourth/export', {
          ...this.queryParams
        }, `cropGrowthReportFourth_${new Date().getTime()}.xlsx`);
      });
    },
    handleLandChange(landId) {
      const selectedLand = this.landOptions.find(item => item.landId === landId);
      if (selectedLand) {
        this.form.landName = selectedLand.landName;
      }
    },
    handleViewImages(images) {
      if (!images) {
        this.$modal.msgWarning("暂无图片");
        return;
      }
      this.currentImages = images.split(',');
      this.imageDialogOpen = true;
    },
    getImageUrl(imagePath) {
      if (!imagePath) return '';
      if (imagePath.startsWith('http://') || imagePath.startsWith('https://')) {
        return imagePath;
      }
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
