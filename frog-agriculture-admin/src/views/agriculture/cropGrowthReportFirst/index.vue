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
            v-hasPermi="['agriculture:cropGrowthReportFirst:add']"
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
            v-hasPermi="['agriculture:cropGrowthReportFirst:edit']"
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
            v-hasPermi="['agriculture:cropGrowthReportFirst:remove']"
          >删除</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['agriculture:cropGrowthReportFirst:export']"
          >导出</el-button>
        </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>

      <el-table v-loading="loading" :data="cropGrowthReportFirstList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="报告 ID" align="center" prop="reportFirstId" />
        <el-table-column label="地块名称" align="center" prop="landName" />
        <el-table-column label="分组数量" align="center" prop="groupCount" width="100" />
        <el-table-column label="垄宽 (cm)" align="center" prop="ridgeWidth" width="100" />
        <el-table-column label="除草效果" align="center" prop="weedControlEffect" width="100">
          <template slot-scope="scope">
            <el-tag size="small" :type="getWeedEffectTag(scope.row.weedControlEffect)">
              {{ scope.row.weedControlEffect }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="整齐度" align="center" prop="neatness" width="100">
          <template slot-scope="scope">
            <el-tag size="small" :type="getNeatnessTag(scope.row.neatness)">
              {{ scope.row.neatness }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="是否有病虫害" align="center" prop="hasPestDisease" width="100">
          <template slot-scope="scope">
            <el-tag size="small" :type="scope.row.hasPestDisease === '0' ? 'success' : 'danger'">
              {{ scope.row.hasPestDisease === '0' ? '否' : '是' }}
            </el-tag>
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
              v-hasPermi="['agriculture:cropGrowthReportFirst:edit']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['agriculture:cropGrowthReportFirst:remove']"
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

    <!-- 添加或修改第一次田间作物生长报告对话框 -->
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
            <el-form-item label="分成几组" prop="groupCount">
              <el-input-number
                v-model="form.groupCount"
                :min="1"
                :max="10"
                :step="1"
                style="width: 100%"
                @change="handleGroupCountChange"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="垄宽 (cm)" prop="ridgeWidth">
              <el-input-number
                v-model="form.ridgeWidth"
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
            <el-form-item label="除草效果" prop="weedControlEffect">
              <el-select v-model="form.weedControlEffect" style="width: 100%">
                <el-option label="优" value="优" />
                <el-option label="良" value="良" />
                <el-option label="差" value="差" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="整齐度" prop="neatness">
              <el-select v-model="form.neatness" style="width: 100%">
                <el-option label="优" value="优" />
                <el-option label="良" value="良" />
                <el-option label="差" value="差" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="是否有病虫害" prop="hasPestDisease">
              <el-radio-group v-model="form.hasPestDisease">
                <el-radio label="0">否</el-radio>
                <el-radio label="1">是</el-radio>
              </el-radio-group>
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
          <el-col :span="12">
            <el-form-item label="调查人" prop="surveyor">
              <el-input v-model="form.surveyor" placeholder="请输入调查人" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <!-- 分组信息动态表格 -->
        <el-row>
          <el-col :span="24">
            <el-divider content-position="left">分组信息（共 {{ form.groupCount }} 组）</el-divider>
            <el-table :data="form.groups" border style="margin-bottom: 20px;">
              <el-table-column label="组名" width="100" align="center">
                <template slot-scope="scope">
                  <span>{{ scope.row.groupName }}</span>
                </template>
              </el-table-column>
              <el-table-column label="5 米株数（左）" width="150" align="center">
                <template slot-scope="scope">
                  <el-input-number
                    v-model="scope.row.plantCountLeft"
                    :min="0"
                    :step="1"
                    style="width: 100%"
                  />
                </template>
              </el-table-column>
              <el-table-column label="5 米株数（右）" width="150" align="center">
                <template slot-scope="scope">
                  <el-input-number
                    v-model="scope.row.plantCountRight"
                    :min="0"
                    :step="1"
                    style="width: 100%"
                  />
                </template>
              </el-table-column>
              <el-table-column label="操作" width="100" align="center">
                <template slot-scope="scope">
                  <el-button
                    size="mini"
                    type="text"
                    icon="el-icon-delete"
                    @click="handleDeleteGroup(scope.$index)"
                  >删除</el-button>
                </template>
              </el-table-column>
            </el-table>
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
import { listCropGrowthReportFirst, getCropGrowthReportFirst, delCropGrowthReportFirst, addCropGrowthReportFirst, updateCropGrowthReportFirst } from "@/api/agriculture/cropGrowthReportFirst";
import { listLand } from "@/api/agriculture/land";
import ImageUpload from "@/components/ImageUpload";

export default {
  name: "CropGrowthReportFirst",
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
      cropGrowthReportFirstList: [],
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
      form: {
        groups: []
      },
      rules: {
        landId: [
          { required: true, message: "请选择地块", trigger: "change" }
        ],
        groupCount: [
          { required: true, message: "请输入分组数量", trigger: "blur" }
        ],
        ridgeWidth: [
          { required: true, message: "请输入垄宽", trigger: "blur" }
        ],
        weedControlEffect: [
          { required: true, message: "请选择除草效果", trigger: "change" }
        ],
        neatness: [
          { required: true, message: "请选择整齐度", trigger: "change" }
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
      listCropGrowthReportFirst(this.queryParams).then(response => {
        this.cropGrowthReportFirstList = response.rows;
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
        reportFirstId: undefined,
        landId: undefined,
        landName: undefined,
        groupCount: 6,
        ridgeWidth: undefined,
        weedControlEffect: undefined,
        neatness: undefined,
        hasPestDisease: '0',
        surveyor: undefined,
        surveyDate: undefined,
        remark: undefined,
        images: undefined,
        groups: []
      };
      this.resetForm("form");
      this.initGroups(6);
    },
    initGroups(count) {
      this.form.groups = [];
      for (let i = 1; i <= count; i++) {
        this.form.groups.push({
          groupName: '第' + this.toChineseNumber(i) + '组',
          plantCountLeft: null,
          plantCountRight: null,
          sortOrder: i
        });
      }
    },
    toChineseNumber(num) {
      const chineseNumbers = ['一', '二', '三', '四', '五', '六', '七', '八', '九', '十'];
      return chineseNumbers[num - 1] || num;
    },
    handleGroupCountChange(count) {
      if (count > 0) {
        this.initGroups(count);
      }
    },
    handleDeleteGroup(index) {
      this.form.groups.splice(index, 1);
      this.form.groupCount = this.form.groups.length;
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
      this.ids = selection.map(item => item.reportFirstId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加第一次田间作物生长报告";
    },
    handleUpdate(row) {
      this.reset();
      const reportFirstId = row.reportFirstId || this.ids[0];
      getCropGrowthReportFirst(reportFirstId).then(response => {
        this.form = response.data;
        if (!this.form.groups || this.form.groups.length === 0) {
          this.initGroups(this.form.groupCount || 6);
        }
        this.open = true;
        this.title = "修改第一次田间作物生长报告";
      });
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.reportFirstId != null) {
            updateCropGrowthReportFirst(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCropGrowthReportFirst(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    handleDelete(row) {
      const reportFirstIds = row.reportFirstId || this.ids;
      this.$modal.confirm('是否确认删除第一次生长报告编号为"' + reportFirstIds + '"的数据项？').then(function() {
        return delCropGrowthReportFirst(reportFirstIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    handleExport() {
      this.$modal.confirm('是否确认导出所有第一次生长报告数据项？').then(() => {
        this.download('/agriculture/cropGrowthReportFirst/export', {
          ...this.queryParams
        }, `cropGrowthReportFirst_${new Date().getTime()}.xlsx`);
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
    },
    getWeedEffectTag(effect) {
      if (effect === '优') return 'success';
      if (effect === '良') return 'warning';
      if (effect === '差') return 'danger';
      return '';
    },
    getNeatnessTag(neatness) {
      if (neatness === '优') return 'success';
      if (neatness === '良') return 'warning';
      if (neatness === '差') return 'danger';
      return '';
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
