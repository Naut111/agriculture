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
            v-hasPermi="['agriculture:cropGrowthReportThird:add']"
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
            v-hasPermi="['agriculture:cropGrowthReportThird:edit']"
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
            v-hasPermi="['agriculture:cropGrowthReportThird:remove']"
          >删除</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['agriculture:cropGrowthReportThird:export']"
          >导出</el-button>
        </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>

      <el-table v-loading="loading" :data="cropGrowthReportThirdList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="报告 ID" align="center" prop="reportThirdId" width="100" />
        <el-table-column label="地块名称" align="center" prop="landName" width="150" />
        <el-table-column label="分区数量" align="center" prop="zoneCount" width="100" />
        <el-table-column label="估产" align="center" prop="yieldEstimate" width="100" />
        <el-table-column label="减产百分比" align="center" prop="yieldReducePercent" width="100">
          <template slot-scope="scope">
            <span>{{ scope.row.yieldReducePercent }}%</span>
          </template>
        </el-table-column>
        <el-table-column label="调查人" align="center" prop="surveyor" width="100" />
        <el-table-column label="调查日期" align="center" prop="surveyDate" width="120" />
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="180">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['agriculture:cropGrowthReportThird:edit']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['agriculture:cropGrowthReportThird:remove']"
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

    <!-- 添加或修改第三次田间作物生长报告对话框 -->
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
            <el-form-item label="分成几区" prop="zoneCount">
              <el-input-number
                v-model="form.zoneCount"
                :min="1"
                :max="10"
                :step="1"
                style="width: 100%"
                @change="handleZoneCountChange"
              />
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
        
        <!-- 分区信息动态表格 -->
        <el-row>
          <el-col :span="24">
            <el-divider content-position="left">分区信息（共 {{ form.zoneCount }} 区）</el-divider>
            <el-table :data="form.zones" border style="margin-bottom: 20px;">
              <el-table-column label="区名" width="100" align="center">
                <template slot-scope="scope">
                  <span>{{ scope.row.zoneName }}</span>
                </template>
              </el-table-column>
              <el-table-column label="总株数" width="120" align="center">
                <template slot-scope="scope">
                  <el-input-number
                    v-model="scope.row.totalPlants"
                    :min="0"
                    :step="1"
                    style="width: 100%"
                  />
                </template>
              </el-table-column>
              <el-table-column label="空秆数" width="120" align="center">
                <template slot-scope="scope">
                  <el-input-number
                    v-model="scope.row.emptyStalks"
                    :min="0"
                    :step="1"
                    style="width: 100%"
                  />
                </template>
              </el-table-column>
              <el-table-column label="自然灾害" width="150" align="center">
                <template slot-scope="scope">
                  <el-input
                    v-model="scope.row.naturalDisaster"
                    placeholder="自然灾害"
                    style="width: 100%"
                  />
                </template>
              </el-table-column>
              <el-table-column label="病虫害" width="150" align="center">
                <template slot-scope="scope">
                  <el-input
                    v-model="scope.row.pestDisease"
                    placeholder="病虫害"
                    style="width: 100%"
                  />
                </template>
              </el-table-column>
              <el-table-column label="肥效" width="120" align="center">
                <template slot-scope="scope">
                  <el-select
                    v-model="scope.row.fertilizerEffect"
                    placeholder="肥效"
                    style="width: 100%"
                  >
                    <el-option label="优" value="优" />
                    <el-option label="良" value="良" />
                    <el-option label="差" value="差" />
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column label="操作" width="100" align="center">
                <template slot-scope="scope">
                  <el-button
                    size="mini"
                    type="text"
                    icon="el-icon-delete"
                    @click="handleDeleteZone(scope.$index)"
                  >删除</el-button>
                </template>
              </el-table-column>
            </el-table>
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
import { listCropGrowthReportThird, getCropGrowthReportThird, delCropGrowthReportThird, addCropGrowthReportThird, updateCropGrowthReportThird } from "@/api/agriculture/cropGrowthReportThird";
import { listLand } from "@/api/agriculture/land";

export default {
  name: "CropGrowthReportThird",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      cropGrowthReportThirdList: [],
      landOptions: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        landName: undefined
      },
      form: {
        zones: []
      },
      rules: {
        landId: [
          { required: true, message: "请选择地块", trigger: "change" }
        ],
        zoneCount: [
          { required: true, message: "请输入分区数量", trigger: "blur" }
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
      listCropGrowthReportThird(this.queryParams).then(response => {
        this.cropGrowthReportThirdList = response.rows;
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
        reportThirdId: undefined,
        landId: undefined,
        landName: undefined,
        zoneCount: 3,
        yieldEstimate: undefined,
        yieldReducePercent: undefined,
        surveyor: undefined,
        surveyDate: undefined,
        remark: undefined,
        zones: []
      };
      this.resetForm("form");
      this.initZones(3);
    },
    initZones(count) {
      this.form.zones = [];
      for (let i = 1; i <= count; i++) {
        this.form.zones.push({
          zoneName: '第' + this.toChineseNumber(i) + '区',
          totalPlants: null,
          emptyStalks: null,
          naturalDisaster: undefined,
          pestDisease: undefined,
          fertilizerEffect: undefined,
          sortOrder: i
        });
      }
    },
    toChineseNumber(num) {
      const chineseNumbers = ['一', '二', '三', '四', '五', '六', '七', '八', '九', '十'];
      return chineseNumbers[num - 1] || num;
    },
    handleZoneCountChange(count) {
      if (count > 0) {
        this.initZones(count);
      }
    },
    handleDeleteZone(index) {
      this.form.zones.splice(index, 1);
      this.form.zoneCount = this.form.zones.length;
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
      this.ids = selection.map(item => item.reportThirdId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加第三次田间作物生长报告";
    },
    handleUpdate(row) {
      this.reset();
      const reportThirdId = row.reportThirdId || this.ids[0];
      getCropGrowthReportThird(reportThirdId).then(response => {
        this.form = response.data;
        if (!this.form.zones || this.form.zones.length === 0) {
          this.initZones(this.form.zoneCount || 3);
        }
        this.open = true;
        this.title = "修改第三次田间作物生长报告";
      });
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.reportThirdId != null) {
            updateCropGrowthReportThird(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCropGrowthReportThird(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    handleDelete(row) {
      const reportThirdIds = row.reportThirdId || this.ids;
      this.$modal.confirm('是否确认删除第三次生长报告编号为"' + reportThirdIds + '"的数据项？').then(function() {
        return delCropGrowthReportThird(reportThirdIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    handleExport() {
      this.$modal.confirm('是否确认导出所有第三次生长报告数据项？').then(() => {
        this.download('/agriculture/cropGrowthReportThird/export', {
          ...this.queryParams
        }, `cropGrowthReportThird_${new Date().getTime()}.xlsx`);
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
