<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="地块名称" prop="landName">
        <el-input
          v-model="queryParams.landName"
          placeholder="请输入地块名称"
          clearable
          size="small"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['agriculture:cropYieldRecord:add']"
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
          v-hasPermi="['agriculture:cropYieldRecord:edit']"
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
          v-hasPermi="['agriculture:cropYieldRecord:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['agriculture:cropYieldRecord:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="yieldRecordList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="测产记录 ID" align="center" prop="yieldRecordId" />
      <el-table-column label="地块名称" align="center" prop="landName" />
      <el-table-column label="分区数量" align="center" prop="zoneCount" />
      <el-table-column label="亩产量 (斤/亩)" align="center" prop="yieldPerMu" />
      <el-table-column label="公顷产量 (斤/公顷)" align="center" prop="yieldPerHectare" />
      <el-table-column label="单穗棒籽粒数" align="center" prop="grainsPerEar" />
      <el-table-column label="百粒重 (g)" align="center" prop="hundredGrainWeight" />
      <el-table-column label="亩有效穗棒数" align="center" prop="effectiveEarsPerMu" />
      <el-table-column label="水分 (%)" align="center" prop="moistureContent" />
      <el-table-column label="测产人员" align="center" prop="surveyor" />
      <el-table-column label="测产日期" align="center" prop="surveyDate" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.surveyDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" fixed="right">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['agriculture:cropYieldRecord:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['agriculture:cropYieldRecord:remove']"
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

    <!-- 添加或修改作物测产记录对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="900px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="140px">
        <el-form-item label="地块选择" prop="landId">
          <el-select v-model="form.landId" filterable @change="handleLandChange" placeholder="请选择地块">
            <el-option
              v-for="item in landOptions"
              :key="item.landId"
              :label="item.landName"
              :value="item.landId"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="分区数量" prop="zoneCount">
          <el-input-number v-model="form.zoneCount" :min="1" :max="20" :step="1" @change="handleZoneCountChange" />
        </el-form-item>

        <el-divider content-position="center">产量信息</el-divider>

        <el-row>
          <el-col :span="12">
            <el-form-item label="亩产量 (斤/亩)" prop="yieldPerMu">
              <el-input-number v-model="form.yieldPerMu" :min="0" :precision="2" :step="0.1" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="公顷产量 (斤/公顷)" prop="yieldPerHectare">
              <el-input-number v-model="form.yieldPerHectare" :min="0" :precision="2" :step="0.1" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="单穗棒籽粒数" prop="grainsPerEar">
              <el-input-number v-model="form.grainsPerEar" :min="0" :step="1" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="百粒重 (g)" prop="hundredGrainWeight">
              <el-input-number v-model="form.hundredGrainWeight" :min="0" :precision="2" :step="0.01" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="亩有效穗棒数" prop="effectiveEarsPerMu">
              <el-input-number v-model="form.effectiveEarsPerMu" :min="0" :step="1" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="水分 (%)" prop="moistureContent">
              <el-input-number v-model="form.moistureContent" :min="0" :max="100" :precision="2" :step="0.1" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-divider content-position="center">分区有效穗棒数</el-divider>

        <el-table :data="form.zones" border style="margin-bottom: 20px;">
          <el-table-column label="区名" width="100" align="center">
            <template slot-scope="scope">
              <span>{{ scope.row.zoneName }}</span>
            </template>
          </el-table-column>
          <el-table-column label="有效穗棒数" align="center">
            <template slot-scope="scope">
              <el-input-number
                v-model="scope.row.effectiveEars"
                :min="0"
                :step="1"
                style="width: 100%"
              />
            </template>
          </el-table-column>
        </el-table>

        <el-form-item label="测产人员" prop="surveyor">
          <el-input v-model="form.surveyor" placeholder="请输入测产人员" />
        </el-form-item>

        <el-form-item label="测产日期" prop="surveyDate">
          <el-date-picker
            v-model="form.surveyDate"
            type="date"
            value-format="yyyy-MM-dd"
            placeholder="选择测产日期"
            style="width: 100%"
          />
        </el-form-item>

        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listCropYieldRecord, getCropYieldRecord, delCropYieldRecord, addCropYieldRecord, updateCropYieldRecord } from "@/api/agriculture/cropYieldRecord";
import { listLand } from "@/api/agriculture/land";

export default {
  name: "CropYieldRecord",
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
      // 作物测产记录表格数据
      yieldRecordList: [],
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
          { required: true, message: "地块不能为空", trigger: "change" }
        ],
        zoneCount: [
          { required: true, message: "分区数量不能为空", trigger: "blur" }
        ]
      }
    };
  },
  created() {
    this.getList();
    this.getLandOptions();
  },
  methods: {
    /** 查询作物测产记录列表 */
    getList() {
      this.loading = true;
      listCropYieldRecord(this.queryParams).then(response => {
        this.yieldRecordList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 获取地块选项 */
    getLandOptions() {
      listLand({ pageNum: 1, pageSize: 1000 }).then(response => {
        this.landOptions = response.rows;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        yieldRecordId: null,
        landId: null,
        landName: null,
        zoneCount: 1,
        yieldPerMu: null,
        yieldPerHectare: null,
        grainsPerEar: null,
        hundredGrainWeight: null,
        effectiveEarsPerMu: null,
        moistureContent: null,
        surveyor: null,
        surveyDate: null,
        remark: null,
        zones: []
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
      this.ids = selection.map(item => item.yieldRecordId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加作物测产记录";
      this.form.zoneCount = 1;
      this.form.zones = [{ zoneName: '一区', effectiveEars: null, sortOrder: 0 }];
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const yieldRecordId = row.yieldRecordId || this.ids[0];
      getCropYieldRecord(yieldRecordId).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改作物测产记录";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.yieldRecordId != null) {
            updateCropYieldRecord(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCropYieldRecord(this.form).then(response => {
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
      const yieldRecordIds = row.yieldRecordId || this.ids;
      this.$modal.confirm('是否确认删除作物测产记录编号为"' + yieldRecordIds + '"的数据项？').then(() => {
        return delCropYieldRecord(yieldRecordIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.$modal.confirm('是否确认导出所有作物测产记录数据项？').then(() => {
        return this.download('agriculture/cropYieldRecord/export', {
          ...this.queryParams
        }, `yield_record_${new Date().getTime()}.xlsx`);
      }).catch(() => {});
    },
    /** 地块选择变更 */
    handleLandChange(landId) {
      const selected = this.landOptions.find(item => item.landId === landId);
      if (selected) {
        this.form.landName = selected.landName;
      }
    },
    /** 分区数量变更 */
    handleZoneCountChange(zoneCount) {
      if (!zoneCount || zoneCount < 1) {
        zoneCount = 1;
        this.form.zoneCount = 1;
      }
      
      const zones = [];
      const zoneNames = ['一区', '二区', '三区', '四区', '五区', '六区', '七区', '八区', '九区', '十区'];
      
      for (let i = 0; i < zoneCount; i++) {
        const existingZone = this.form.zones && this.form.zones[i];
        zones.push({
          zoneName: i < zoneNames.length ? zoneNames[i] : `第${i + 1}区`,
          effectiveEars: existingZone ? existingZone.effectiveEars : null,
          sortOrder: i
        });
      }
      
      this.form.zones = zones;
    }
  }
};
</script>
