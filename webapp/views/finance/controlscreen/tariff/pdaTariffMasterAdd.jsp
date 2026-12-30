<style>
/* every rule is under .pdt-page, so no other screen is affected */
.pdt-page { background: #f0f3f4; padding-bottom: 0; }
.pdt-page .pdt-hero { display: flex; align-items: center; flex-wrap: wrap; padding: 14px 40px 22px; color: #fff;
  background: #263548; border-radius: 0 0 8px 8px; }
.pdt-page .pdt-crumbs { width: 100%; }
.pdt-page .pdt-crumbs .breadcrumb > li:last-child a { pointer-events: none; cursor: default; }
.pdt-page .pdt-crumbs .breadcrumb { background: transparent; margin-bottom: 8px; }
.pdt-page .pdt-crumbs .breadcrumb a, .pdt-page .pdt-crumbs .breadcrumb > li:before { color: #fff; }
.pdt-page .pdt-icon { width: 40px; height: 40px; line-height: 40px; text-align: center; border-radius: 8px;
  background: #263548; color: #fff; font-size: 18px; margin-right: 14px; flex: none; }
.pdt-page .pdt-hero .pdt-icon { width: 52px; height: 52px; line-height: 52px; font-size: 24px; background: rgba(255,255,255,.2); }
.pdt-page .pdt-hero .pdt-crumbs a:hover { color: #23b7e5; }
.pdt-page .pdt-title { font-size: 24px; font-weight: bold; margin: 0; color: #fff; }
.pdt-page .pdt-badges { margin-left: auto; }
.pdt-page .pdt-badge { display: inline-block; padding: 6px 14px; border-radius: 16px; font-weight: bold; margin-left: 8px;
  background: rgba(255,255,255,.22); }
.pdt-page .pdt-badge.pdt-mode { background: #fef3c7; color: #92400e; }
.pdt-page .pdt-body { padding: 24px 40px; }
.pdt-page .pdt-card { background: #fff; border: 1px solid #dee5e7; border-left: 3px solid #263548; border-radius: 8px; margin-bottom: 22px; }
.pdt-page .pdt-card-head { display: flex; align-items: center; flex-wrap: wrap; padding: 14px 20px; background: #f6f8f8;
  border-bottom: 1px solid #dee5e7; border-radius: 0 8px 0 0; }
.pdt-page .pdt-card-title { font-size: 15px; font-weight: bold; }
.pdt-page .pdt-card-sub { color: #64748b; font-size: 12px; }
.pdt-page .pdt-card-tools { margin-left: auto; }
.pdt-page .pdt-card-body { padding: 18px 20px 4px; }
.pdt-page .pdt-field { margin-bottom: 16px; }
.pdt-page .pdt-field > label { font-size: 12px; color: #334155; font-weight: normal; }
.pdt-page .pdt-req { color: #dc2626; }
.pdt-page .pdt-lock { margin-left: auto; padding: 8px 14px; border-radius: 6px; background: #fffbeb; border: 1px solid #fde68a; color: #92400e; }
.pdt-page .pdt-chip { display: inline-block; padding: 8px 16px; border-radius: 18px; background: #263548; color: #fff; font-weight: bold; margin-left: 6px; }
.pdt-page .pdt-table { width: 100%; margin: 0; }
.pdt-page .pdt-table th { background: #f6f8f8; color: #263548; text-transform: uppercase; font-size: 12px; padding: 12px 20px; }
.pdt-page .pdt-table td { padding: 10px 20px; border-top: 1px solid #edf1f2; vertical-align: middle; }
.pdt-page .pdt-rate { max-width: 240px; }
.pdt-page .pdt-rate .input-group-addon { background: #fff; color: #94a3b8; font-weight: bold; font-size: 11px; min-width: 46px; }
.pdt-page .pdt-rate input { font-weight: bold; }
.pdt-page .pdt-total td { font-weight: bold; font-size: 16px; background: #f6f8f8; }
.pdt-page .pdt-footer { display: flex; align-items: center; flex-wrap: wrap; padding: 14px 40px; background: #fff;
  border-top: 1px solid #dee5e7; }
.pdt-page .pdt-footer .pdt-hint { color: #64748b; flex: 1; }
.pdt-page .pdt-footer .pdt-actions { flex: 1; text-align: center; }
.pdt-page .pdt-footer .pdt-actions button { min-width: 130px; margin: 0 6px; }
.pdt-page .pdt-footer .pdt-space { flex: 1; }
@media (max-width: 768px) {
  .pdt-page .pdt-hero, .pdt-page .pdt-body, .pdt-page .pdt-footer { padding-left: 12px; padding-right: 12px; }
  .pdt-page .pdt-footer .pdt-space { display: none; }
}
/* Add Cost Type popup: the dialog opens outside .pdt-page, so these hang on its own .pdt-dialog class */
.ngdialog.ngdialog-theme-default.pdt-dialog .ngdialog-content { width: 720px; max-width: 95%; padding: 18px !important; background: #fff !important; border-radius: 14px; }
.ngdialog.ngdialog-theme-default.pdt-dialog.pdt-alert .ngdialog-content { width: 470px; }
.pdt-dialog .pdt-m-text { font-size: 15px; color: #263548; text-align: center; padding: 6px 0; }
.pdt-dialog input::placeholder { text-transform: none; }
.pdt-dialog .pdt-m-head { display: flex; align-items: center; padding: 20px 26px; background: #263548; color: #fff; }
.pdt-dialog .pdt-m-icon { width: 48px; height: 48px; line-height: 48px; text-align: center; border-radius: 10px; margin-right: 16px;
  background: rgba(255,255,255,.18); font-size: 20px; flex: none; }
.pdt-dialog .pdt-m-title { font-size: 18px; font-weight: bold; }
.pdt-dialog .pdt-m-sub { font-size: 12px; color: #d5dbe3; }
.pdt-dialog .pdt-m-badge { margin-left: auto; padding: 4px 16px; border-radius: 16px; background: rgba(255,255,255,.2); font-weight: bold; font-size: 11px; }
.pdt-dialog .pdt-m-close { margin-left: 16px; border: 0; background: transparent; color: #fff; font-size: 18px; opacity: .7; }
.pdt-dialog .pdt-m-close:hover { opacity: 1; }
.pdt-dialog .pdt-m-body { padding: 22px 26px; background: #f6f8f8; }
.pdt-dialog .pdt-m-section { border-left: 4px solid #23b7e5; padding-left: 10px; margin-bottom: 14px; color: #263548;
  font-size: 12px; font-weight: bold; text-transform: uppercase; letter-spacing: .5px; }
.pdt-dialog .pdt-m-box { background: #fff; border: 1px solid #dee5e7; border-radius: 10px; padding: 18px 22px 8px; }
.pdt-dialog .pdt-m-box label { font-weight: normal; color: #263548; }
.pdt-dialog .pdt-m-box .form-control { height: 38px; border-radius: 8px; }
.pdt-dialog .pdt-m-foot { display: flex; align-items: center; flex-wrap: wrap; padding: 16px 26px; background: #fff; border-top: 1px solid #dee5e7; }
.pdt-dialog .pdt-m-foot .pdt-m-hint { color: #64748b; font-size: 13px; }
.pdt-dialog .pdt-m-foot .pdt-m-actions { margin-left: auto; }
.pdt-dialog .pdt-m-foot .btn { min-width: 110px; margin-left: 8px; border-radius: 6px; font-weight: bold; }
</style>
<div class="pdt-page">
 <div class="pdt-hero">
  <div class="pdt-crumbs"><state-breadcrumbs></state-breadcrumbs></div>
  <div class="pdt-icon"><i class="fa fa-anchor"></i></div>
  <div>
   <h3 class="pdt-title">{{isView ? 'View' : (isEdit ? 'Edit' : 'New')}} Tariff Master</h3>
   <div>Manage cost details by vessel, port and validity period.</div>
  </div>
  <div class="pdt-badges">
   <span class="pdt-badge pdt-mode">{{isView ? 'Viewing' : (isEdit ? 'Editing' : 'New')}}</span>
  </div>
 </div>

 <form name="pdaTariffMasterForm" role="form">
 <div class="pdt-body">
  <div class="pdt-card">
   <div class="pdt-card-head">
    <div class="pdt-icon"><i class="fa fa-sliders"></i></div>
    <div>
     <div class="pdt-card-title">Tariff Details</div>
     <div class="pdt-card-sub">Vessel, port, terminal and currency for this tariff.</div>
    </div>
   </div>
   <div class="pdt-card-body">
    <div class="row">
     <div class="col-md-3 col-sm-6 pdt-field">
      <label>Vessel Name <span class="pdt-req">*</span></label>
      <selectivity list="vesselList" property="pda.vesselCode" id="pdaVessel" ng-if="!isLocked"></selectivity>
      <input type="text" class="form-control input-sm" value="{{pda.vesselCode}} - {{pda.vesselName}}" ng-if="isLocked" disabled />
     </div>
     <div class="col-md-3 col-sm-6 pdt-field">
      <label>Port Code <span class="pdt-req">*</span></label>
      <selectivity list="portList" property="pda.portCode" id="pdaPort" ng-if="!isLocked"></selectivity>
      <input type="text" class="form-control input-sm" value="{{pda.portCode}}" ng-if="isLocked" disabled />
     </div>
     <div class="col-md-3 col-sm-6 pdt-field">
      <label>Terminal Code</label>
      <input type="text" class="form-control input-sm" ng-model="pda.terminalCode" maxlength="50"
       style="text-transform: uppercase;" ng-disabled="isLocked" />
     </div>
     <div class="col-md-3 col-sm-6 pdt-field">
      <label>Currency <span class="pdt-req">*</span></label>
      <selectivity list="currencyList" property="pda.currencyCode" id="pdaCurrency" ng-if="!isLocked"></selectivity>
      <input type="text" class="form-control input-sm" value="{{pda.currencyCode}}" ng-if="isLocked" disabled />
     </div>
    </div>
   </div>
  </div>
  <div class="pdt-card">
   <div class="pdt-card-head">
    <div class="pdt-icon"><i class="fa fa-calendar"></i></div>
    <div>
     <div class="pdt-card-title">Validity</div>
     <div class="pdt-card-sub">Period this tariff applies to.</div>
    </div>
    <div class="pdt-lock" ng-if="isEdit">
     <i class="fa fa-lock"></i> Only Valid To, cost details and attachments can be changed while editing
    </div>
   </div>
   <div class="pdt-card-body">
    <div class="row">
     <div class="col-md-3 col-sm-6 pdt-field">
      <label>Validity From <span class="pdt-req">*</span></label>
      <div ng-if="!isLocked">
       <ng-bs3-datepicker ng-model="pda.validityFrom" id="pdaValidityFrom" placeholder="dd/mm/yyyy" date-format="DD/MM/YYYY"></ng-bs3-datepicker>
      </div>
      <input type="text" class="form-control input-sm" value="{{pda.validityFrom}}" ng-if="!(!isLocked)" disabled />
     </div>
     <div class="col-md-3 col-sm-6 pdt-field">
      <label>Validity To <span class="pdt-req">*</span></label>
      <div ng-if="!isView">
       <ng-bs3-datepicker ng-model="pda.validityTo" id="pdaValidityTo" placeholder="dd/mm/yyyy" date-format="DD/MM/YYYY"></ng-bs3-datepicker>
      </div>
      <input type="text" class="form-control input-sm" value="{{pda.validityTo}}" ng-if="!(!isView)" disabled />
     </div>
    </div>
   </div>
  </div>
  <div class="pdt-card">
   <div class="pdt-card-head">
    <div class="pdt-icon"><i class="fa fa-table"></i></div>
    <div>
     <div class="pdt-card-title">Cost Details</div>
     <div class="pdt-card-sub">Amount for each cost type, in the selected currency.</div>
    </div>
    <div class="pdt-card-tools">
     <button type="button" class="btn btn-sm btn-info" ng-click="addRow()" ng-if="!isView"><i class="fa fa-plus"></i> Add Row</button>
     <button type="button" class="btn btn-sm btn-info" ng-click="openCostType()" ng-if="!isView"><i class="fa fa-plus-circle"></i> Add Cost Type</button>
     <span class="pdt-chip">{{pda.costDetails.length}} Cost Items</span>
    </div>
   </div>
   <div class="">
    <table class="pdt-table">
     <thead>
      <tr>
       <th style="width: 80px;">S.No</th>
       <th>Cost Detail / Particular / Category</th>
       <th>Amount <span ng-if="pda.currencyCode">({{pda.currencyCode}})</span></th>
       <th style="width: 90px;" ng-if="!isView">Action</th>
      </tr>
     </thead>
     <tbody>
      <tr ng-repeat="row in pda.costDetails">
       <td>{{$index + 1}}</td>
       <td>
        <div ng-if="!isView && row.isActive != 'N' && costTypeOptions.length">
         <selectivity list="costTypeOptions" property="row.costTypeId" id="costType{{$index}}"></selectivity>
        </div>
        <span ng-if="isView || row.isActive == 'N'">{{row.costTypeName}}</span>
       </td>
       <td>
        <div class="input-group pdt-rate">
         <span class="input-group-addon">{{pda.currencyCode}}</span>
         <input type="text" class="form-control input-sm text-right" ng-model="row.amount" maxlength="16" ng-disabled="isView" />
        </div>
       </td>
       <td ng-if="!isView">
        <button type="button" class="btn btn-link btn-sm" title="Delete row" ng-click="removeRow($index)"><i class="fa fa-trash fa-lg text-danger-dker"></i></button>
       </td>
      </tr>
      <tr class="pdt-total">
       <td></td>
       <td>Grand Total</td>
       <td><div class="pdt-rate text-right">{{pda.currencyCode}} {{getTotal() | number:2}}</div></td>
       <td ng-if="!isView"></td>
      </tr>
     </tbody>
    </table>
   </div>
  </div>
  <div class="pdt-card">
   <div class="pdt-card-head">
    <div class="pdt-icon"><i class="fa fa-paperclip"></i></div>
    <div>
     <div class="pdt-card-title">Supporting Documents</div>
     <div class="pdt-card-sub">One file for each category.</div>
    </div>
   </div>
   <div class="pdt-card-body">
    <div class="row">
       <div class="col-md-4">
        <label class="control-label">Port General Tariff</label>
        <div class="input-group" ng-if="!isView">
         <input type="file" class="form-control input-sm" id="pdaFile_portTariff" accept=".pdf,.doc,.docx,.xls,.xlsx"
          onchange="angular.element(this).scope().uploadFile(this, 'portTariff')" />
         <span class="input-group-btn">
          <button type="button" class="btn btn-info input-sm" title="Add File" ng-click="adduploadfiles('portTariff')">
           <i class="fa fa-plus"></i>
          </button>
         </span>
        </div>
        <div ng-if="pda.portTariffFileName">
         1 ) <a ng-href="viewLibraryFiles/pdaTariff/{{pda.pdaTariffId}}/portTariff/{{pda.portTariffFileName}}"
          download="{{pda.portTariffFileName}}" target="_self" class="font-blue">{{pda.portTariffFileName}}</a>
         <button type="button" class="btn btn-default input-sm" title="Delete file" ng-click="deleteuploadfiles('portTariff')" ng-if="!isView">
          <i class="fa fa-trash"></i>
         </button>
        </div>
        <div ng-if="files.portTariff">
         1 ) <a class="font-blue">{{files.portTariff.name}}</a>
         <button type="button" class="btn btn-default input-sm" title="Delete file" ng-click="deleteuploadfiles('portTariff')">
          <i class="fa fa-trash"></i>
         </button>
        </div>
       </div>
       <div class="col-md-4">
        <label class="control-label">Calculation Excel</label>
        <div class="input-group" ng-if="!isView">
         <input type="file" class="form-control input-sm" id="pdaFile_calcExcel" accept=".xls,.xlsx"
          onchange="angular.element(this).scope().uploadFile(this, 'calcExcel')" />
         <span class="input-group-btn">
          <button type="button" class="btn btn-info input-sm" title="Add File" ng-click="adduploadfiles('calcExcel')">
           <i class="fa fa-plus"></i>
          </button>
         </span>
        </div>
        <div ng-if="pda.calcExcelFileName">
         1 ) <a ng-href="viewLibraryFiles/pdaTariff/{{pda.pdaTariffId}}/calcExcel/{{pda.calcExcelFileName}}"
          download="{{pda.calcExcelFileName}}" target="_self" class="font-blue">{{pda.calcExcelFileName}}</a>
         <button type="button" class="btn btn-default input-sm" title="Delete file" ng-click="deleteuploadfiles('calcExcel')" ng-if="!isView">
          <i class="fa fa-trash"></i>
         </button>
        </div>
        <div ng-if="files.calcExcel">
         1 ) <a class="font-blue">{{files.calcExcel.name}}</a>
         <button type="button" class="btn btn-default input-sm" title="Delete file" ng-click="deleteuploadfiles('calcExcel')">
          <i class="fa fa-trash"></i>
         </button>
        </div>
       </div>
       <div class="col-md-4">
        <label class="control-label">New Charges, Increments or Changes</label>
        <div class="input-group" ng-if="!isView">
         <input type="file" class="form-control input-sm" id="pdaFile_changes" accept=".pdf,.doc,.docx,.xls,.xlsx"
          onchange="angular.element(this).scope().uploadFile(this, 'changes')" />
         <span class="input-group-btn">
          <button type="button" class="btn btn-info input-sm" title="Add File" ng-click="adduploadfiles('changes')">
           <i class="fa fa-plus"></i>
          </button>
         </span>
        </div>
        <div ng-if="pda.changesFileName">
         1 ) <a ng-href="viewLibraryFiles/pdaTariff/{{pda.pdaTariffId}}/changes/{{pda.changesFileName}}"
          download="{{pda.changesFileName}}" target="_self" class="font-blue">{{pda.changesFileName}}</a>
         <button type="button" class="btn btn-default input-sm" title="Delete file" ng-click="deleteuploadfiles('changes')" ng-if="!isView">
          <i class="fa fa-trash"></i>
         </button>
        </div>
        <div ng-if="files.changes">
         1 ) <a class="font-blue">{{files.changes.name}}</a>
         <button type="button" class="btn btn-default input-sm" title="Delete file" ng-click="deleteuploadfiles('changes')">
          <i class="fa fa-trash"></i>
         </button>
        </div>
       </div>
    </div>
   </div>
  </div>
 </div>
 </form>

 <div class="pdt-footer">
  <div class="pdt-hint"><i class="fa fa-info-circle"></i> Vessel, Port, Validity From, Validity To and Currency are mandatory</div>
  <div class="pdt-actions">
   <button type="button" class="btn btn-danger" ng-click="cancel()"><i class="fa fa-times-circle"></i> Cancel</button>
   <button type="button" class="btn btn-success" ng-click="save()" ng-if="!isView" ng-disabled="isSaving">
    <i class="fa fa-save"></i> {{isEdit ? 'Update' : 'Save'}}
   </button>
  </div>
  <div class="pdt-space"></div>
 </div>
</div>

<script type="text/ng-template" id="pdaCostTypeModal">
<div class="pdt-m-head">
 <div class="pdt-m-icon"><i class="fa fa-plus-square"></i></div>
 <div>
  <div class="pdt-m-title">Add Cost Type</div>
  <div class="pdt-m-sub">Create a new cost type for the cost details.</div>
 </div>
 <span class="pdt-m-badge">NEW</span>
 <button type="button" class="pdt-m-close" title="Close" ng-click="closeCostType()"><i class="fa fa-times"></i></button>
</div>
<div class="pdt-m-body">
 <div class="pdt-m-section">Cost Type Details</div>
 <div class="pdt-m-box">
  <div class="row">
   <div class="col-sm-6 form-group">
    <label>Cost Type Name</label>
    <input type="text" class="form-control" ng-model="costType.costTypeName" maxlength="100"
     placeholder="e.g. GEAR BOX CHARGES" style="text-transform: uppercase;" />
   </div>
   <div class="col-sm-6 form-group">
    <label>Remarks</label>
    <input type="text" class="form-control" ng-model="costType.remarks" maxlength="500" placeholder="Optional remarks" />
   </div>
  </div>
  <div class="checkbox">
   <label><input type="checkbox" ng-model="costType.isActive" ng-true-value="'Y'" ng-false-value="'N'" /> Active</label>
  </div>
 </div>
</div>
<div class="pdt-m-foot">
 <div class="pdt-m-hint"><i class="fa fa-info-circle"></i> Cost Type Name is mandatory</div>
 <div class="pdt-m-actions">
  <button type="button" class="btn btn-success" ng-click="saveCostType()" ng-disabled="costType.saving">
   <i class="fa fa-save"></i> Save
  </button>
  <button type="button" class="btn btn-danger" ng-click="closeCostType()">
   <i class="fa fa-times-circle"></i> Cancel
  </button>
 </div>
</div>
</script>

<script type="text/ng-template" id="pdaFileDeleteModal">
<div class="modal-header">Are you sure you want to delete {{deleteFileName}}?</div>
<div class="modal-footer">
 <button class="btn btn-info" type="button" ng-click="confirm()">OK</button>
 <button class="btn btn-danger" type="button" ng-click="closeThisDialog()">Cancel</button>
</div>
</script>

<script type="text/ng-template" id="pdaAlertModal">
<div class="pdt-m-head">
 <div class="pdt-m-icon"><i class="fa fa-exclamation-triangle"></i></div>
 <div class="pdt-m-title">{{alertTitle}}</div>
</div>
<div class="pdt-m-body">
 <div class="pdt-m-text">{{alertMessage}}</div>
</div>
<div class="pdt-m-foot">
 <div class="pdt-m-actions">
  <button type="button" class="btn btn-success" ng-click="closeThisDialog()">OK</button>
 </div>
</div>
</script>
