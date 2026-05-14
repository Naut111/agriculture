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
        <el-form-item label="整地方式" prop="tillageMethod">
          <el-select
            v-model="queryParams.tillageMethod"
            placeholder="请选择整地方式"
            clearable
          >
            <el-option label="秋整地" value="秋整地" />
            <el-option label="春整地" value="春整地" />
            <el-option label="无" value="无" />
          </el-select>
        </el-form-item>
        <el-form-item label="整地效果" prop="tillageEffect">
          <el-select
            v-model="queryParams.tillageEffect"
            placeholder="请选择整地效果"
            clearable
          >
            <el-option label="优" value="优" />
            <el-option label="良" value="良" />
            <el-option label="中" value="中" />
            <el-option label="差" value="差" />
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
            v-hasPermi="['agriculture:tillage:add']"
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
            v-hasPermi="['agriculture:tillage:edit']"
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
            v-hasPermi="['agriculture:tillage:remove']"
          >删除</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button
            type="warning"
            plain
            icon="el-icon-download"
            size="mini"
            @click="handleExport"
            v-hasPermi="['agriculture:tillage:export']"
          >导出</el-button>
        </el-col>
        <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
      </el-row>

      <el-table v-loading="loading" :data="tillageList" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="整地 ID" align="center" prop="tillageId" />
        <el-table-column label="地块名称" align="center" prop="landName" />
        <el-table-column label="整地方式" align="center" prop="tillageMethod">
          <template slot-scope="scope">
            <el-tag size="small" :type="getTillageMethodTag(scope.row.tillageMethod)">
              {{ scope.row.tillageMethod }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="整地时间" align="center" prop="startDate" width="180">
          <template slot-scope="scope">
            <span>{{ scope.row.startDate }} 至 {{ scope.row.endDate }}</span>
          </template>
        </el-table-column>
        <el-table-column label="整地方法" align="center" prop="tillageTechnique" />
        <el-table-column label="农机手" align="center" prop="operatorName" />
        <el-table-column label="农机手电话" align="center" prop="operatorPhone" />
        <el-table-column label="整地效果" align="center" prop="tillageEffect">
          <template slot-scope="scope">
            <el-tag size="small" :type="getTillageEffectTag(scope.row.tillageEffect)">
              {{ scope.row.tillageEffect }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="实际面积 (亩)" align="center" prop="actualArea" />
        <el-table-column label="整地照片" align="center" prop="tillageImages" width="100">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-picture-outline"
              @click="handleViewImages(scope.row.tillageImages)"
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
              v-hasPermi="['agriculture:tillage:edit']"
            >修改</el-button>
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['agriculture:tillage:remove']"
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

    <!-- 添加或修改整地信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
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
            <el-form-item label="整地方式" prop="tillageMethod">
              <el-radio-group v-model="form.tillageMethod">
                <el-radio label="秋整地">秋整地</el-radio>
                <el-radio label="春整地">春整地</el-radio>
                <el-radio label="无">无</el-radio>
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
            <el-form-item label="整地方法" prop="tillageTechnique">
              <el-radio-group v-model="form.tillageTechnique">
                <el-radio label="翻旋起垄镇压">翻旋起垄镇压</el-radio>
                <el-radio label="旋地起垄镇压">旋地起垄镇压</el-radio>
                <el-radio label="耙地起垄镇压">耙地起垄镇压</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="实际整地面积" prop="actualArea">
              <el-input-number v-model="form.actualArea" :min="0" :precision="2" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="农机手姓名" prop="operatorName">
              <el-input v-model="form.operatorName" placeholder="请输入农机手姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="农机手电话" prop="operatorPhone">
              <el-input v-model="form.operatorPhone" placeholder="请输入农机手电话" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="12">
            <el-form-item label="整地效果" prop="tillageEffect">
              <el-radio-group v-model="form.tillageEffect">
                <el-radio label="优">优</el-radio>
                <el-radio label="良">良</el-radio>
                <el-radio label="中">中</el-radio>
                <el-radio label="差">差</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row>
          <el-col :span="24">
            <el-form-item label="整地照片" prop="tillageImages">
              <image-upload v-model="form.tillageImages" :limit="5" />
              <div class="upload-tip" style="margin-top: 5px; color: #909399; font-size: 12px;">
                请上传整地照片，最多 5 张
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
    <el-dialog title="整地照片" :visible.sync="imageDialogVisible" width="800px" append-to-body>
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
import { listTillage, getTillage, getTillageByLandId, delTillage, addTillage, updateTillage } from "@/api/agriculture/tillage";
import { listLand } from "@/api/agriculture/land";
import ImageUpload from "@/components/ImageUpload";

export default {
  name: "Tillage",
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
      // 整地信息表格数据
      tillageList: [],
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
        landName: null,
        tillageMethod: null,
        tillageEffect: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        landId: [
          { required: true, message: "请选择地块", trigger: "change" }
        ],
        tillageMethod: [
          { required: true, message: "整地方式不能为空", trigger: "change" }
        ],
        startDate: [
          { required: true, message: "开始日期不能为空", trigger: "change" }
        ],
        endDate: [
          { required: true, message: "结束日期不能为空", trigger: "change" }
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
    /** 查询整地信息列表 */
    getList() {
      this.loading = true;
      listTillage(this.queryParams).then(response => {
        this.tillageList = response.rows;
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
        tillageId: null,
        landId: null,
        landName: null,
        tillageMethod: null,
        startDate: null,
        endDate: null,
        tillageTechnique: null,
        operatorName: null,
        operatorPhone: null,
        tillageEffect: null,
        tillageImages: null,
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
      this.ids = selection.map(item => item.tillageId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加整地信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const tillageId = row.tillageId || this.ids;
      getTillage(tillageId).then(response => {
        this.form = response.data;
        // 确保地块 ID 是数字类型
        if (this.form.landId) {
          this.form.landId = Number(this.form.landId);
        }
        this.open = true;
        this.title = "修改整地信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.tillageId != null) {
            updateTillage(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addTillage(this.form).then(response => {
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
      const tillageIds = row.tillageId || this.ids;
      this.$modal.confirm('是否确认删除整地信息编号为"' + tillageIds + '"的数据项？').then(() => {
        return delTillage(tillageIds);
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
        return this.download('agriculture/tillage/export', {
          ...this.queryParams
        }, `tillage_${new Date().getTime()}.xlsx`);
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
    /** 地块名称失去焦点时，根据名称查询地块 ID */
    handleLandNameBlur() {
      if (this.form.landName && this.form.landName.trim()) {
        // 这里可以调用 API 根据地块名称查询地块 ID
        // 简化处理，暂时不实现
      }
    },
    /** 获取整地方式标签类型 */
    getTillageMethodTag(method) {
      const tagMap = {
        '秋整地': 'warning',
        '春整地': 'success',
        '无': 'info'
      };
      return tagMap[method] || '';
    },
    /** 获取整地效果标签类型 */
    getTillageEffectTag(effect) {
      const tagMap = {
        '优': 'success',
        '良': 'primary',
        '中': 'warning',
        '差': 'danger'
      };
      return tagMap[effect] || '';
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
