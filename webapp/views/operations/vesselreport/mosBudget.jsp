<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%-- Shared by MOS Budget vs Actual (F3896) and MOS Projection vs Actual (F3904); the route picks the plan,
     and these spans hand this user's rights on both screens to the controller. --%>
<div class="wrapper-md" ng-controller="mosBudgetCtrl">
 <security:authorize access="hasRole('F3896_UP')"><span ng-init="rights.BUDGET.UP = true"></span></security:authorize>
 <security:authorize access="hasRole('F3896_D')"><span ng-init="rights.BUDGET.D = true"></span></security:authorize>
 <security:authorize access="hasRole('F3904_UP')"><span ng-init="rights.PROJECTION.UP = true"></span></security:authorize>
 <security:authorize access="hasRole('F3904_D')"><span ng-init="rights.PROJECTION.D = true"></span></security:authorize>
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="mosBudgetForm" novalidate>
    <div class="row">
     <div class="col-md-3">
      <div class="form-group form-group-label-left">
       <label class="col-md-5 control-label">Financial Year <span style="color: red;">*</span></label>
       <div class="col-md-7">
        <input class="form-control input-sm" type="number" min="2000" max="2200" ng-model="budget.financialYear" ng-change="loadStatus()" required />
       </div>
      </div>
     </div>
     <div class="col-md-4">
      <div class="form-group form-group-label-left">
       <label class="col-md-4 control-label">Upload Type <span style="color: red;">*</span></label>
       <div class="col-md-8">
        <div class="btn-group btn-group-sm">
         <button type="button" class="btn" ng-repeat="type in uploadTypes" ng-class="budget.uploadType == type.code ? 'btn-primary' : 'btn-default'" ng-click="setUploadType(type.code)">{{type.text}}</button>
        </div>
       </div>
      </div>
     </div>
     <div class="col-md-3">
      <div class="form-group form-group-label-left">
       <label class="col-md-4 control-label">Period <span style="color: red;">*</span></label>
       <div class="col-md-8">
        <select class="form-control input-sm" ng-model="budget.period" ng-options="period.code as period.text for period in periods"></select>
       </div>
      </div>
     </div>
    </div>
    <div ng-if="can('UP')">
    <div class="row">
     <div class="col-md-7">
      <div class="form-group form-group-label-left">
       <label class="col-md-3 control-label">{{word}} File</label>
       <div class="col-md-9">
        <input type="file" id="mosBudgetFile" class="form-control input-sm" accept=".xlsx" onchange="angular.element(this).scope().selectBudgetFile(this)" />
        <span class="help-block" ng-if="selectedFile">{{selectedFile.name}}</span>
       </div>
      </div>
     </div>
    </div>
    </div>
    <div class="row">
     <div class="col-md-12">
      <p class="text-muted" ng-if="budget.uploadType == 'OPERATION'">Operation {{word.toLowerCase()}}: the MOS {{word}} Upload Template, for {{quarterly ? 'one quarter' : 'one quarter or the full year'}}, with a <b>{{quarterly ? 'Quarter' : 'Budget Month'}}</b> column. Actuals are reported only for uploaded voyages and quarters. Actual TEUs are approved BA1000 loadings by sailing month<span ng-if="quarterly">, totalled per quarter</span>, and each {{quarterly ? "quarter" : "month"}}'s Revenue and Operation Cost is its share of the voyage by loaded TEUs.</p>
      <p class="text-muted" ng-if="budget.uploadType == 'ADMIN'">Admin cost: the HR &amp; Admin {{word.toLowerCase()}} as a single sheet (Account Codes, Expense Description and period columns such as {{quarterly ? 'Q1' : 'Jan'}}-{{budget.financialYear % 100}} {{word}} (AED)), in AED or USD. AED is converted at 3.6725. Actual admin cost is read from the Marsa Ocean GL on the uploaded accounts. Profit = Revenue less Operation Cost and Admin Cost.</p>
     </div>
    </div>
    <div class="form-actions">
     <button class="btn btn-default" type="button" ng-click="downloadTemplate()"><i class="fa fa-download"></i> {{budget.uploadType == 'ADMIN' ? 'Download Admin Cost Template' : 'Download Operation Template'}}</button>
     <button class="btn btn-primary" type="button" ng-if="can('UP')" ng-click="uploadBudget()" ng-disabled="uploading"><i class="fa fa-upload"></i> {{uploading ? 'Uploading...' : (budget.uploadType == 'ADMIN' ? 'Upload Admin Cost' : 'Upload Operation ' + word)}}</button>
     <button class="btn btn-success" type="button" ng-click="exportBudgetVsActual()"><i class="fa fa-file-excel-o"></i> Export {{word}} vs Actual</button>
    </div>
   </form>
  </div>
 </div>
 <div class="panel panel-default">
  <div class="panel-heading">{{word}} vs Actual Charts</div>
  <div class="panel-body">
   <p class="text-muted" ng-if="!chartData">No active {{word.toLowerCase()}} upload found for this financial year.</p>
   <div ng-if="chartData">
    <div class="mos-budget-period">{{chartPeriodText}}</div>
    <div class="row">
     <div class="col-md-4 col-sm-6" ng-repeat="kpi in kpis">
      <div class="mos-budget-kpi">
       <div class="mos-budget-kpi-title">{{kpi.label}}</div>
       <table class="mos-budget-kpi-values">
        <tr><td>{{word}}</td><td class="mos-budget-kpi-value">{{kpi.budget | number:0}}</td></tr>
        <tr><td>Actual</td><td class="mos-budget-kpi-value">{{kpi.actual | number:0}}</td></tr>
        <tr><td>Variance</td><td class="mos-budget-kpi-value" ng-class="{'mos-budget-good': kpi.variance != 0 && kpi.good, 'mos-budget-bad': kpi.variance != 0 && !kpi.good}">{{kpi.variance > 0 ? '+' : ''}}{{kpi.variance | number:0}}</td></tr>
       </table>
      </div>
     </div>
    </div>
    <div class="mos-budget-chart-controls">
     <div class="btn-group btn-group-sm">
      <button type="button" class="btn" ng-repeat="measure in chartMeasures" ng-class="chartOptions.measure == measure.code ? 'btn-primary' : 'btn-default'" ng-click="setChartMeasure(measure.code)">{{measure.text}}</button>
     </div>
     <div class="btn-group btn-group-sm" ng-if="chartViews.length > 1">
      <button type="button" class="btn" ng-repeat="view in chartViews" ng-class="chartOptions.view == view.code ? 'btn-primary' : 'btn-default'" ng-click="setChartView(view.code)">{{view.text}}</button>
     </div>
     <span class="mos-budget-legend"><span class="mos-budget-swatch mos-budget-swatch-budget"></span>{{word}}<span class="mos-budget-swatch mos-budget-swatch-above"></span>{{isCostMeasure() ? 'Actual at or under ' + word.toLowerCase() : 'Actual at or above ' + word.toLowerCase()}}<span class="mos-budget-swatch mos-budget-swatch-below"></span>{{isCostMeasure() ? 'Actual over ' + word.toLowerCase() : 'Actual below ' + word.toLowerCase()}}</span>
    </div>
    <div class="row">
     <div class="col-md-8"><div id="mosBudgetMainChart" class="mos-budget-chart"></div></div>
     <div class="col-md-4"><div id="mosBudgetYtdChart" class="mos-budget-chart"></div></div>
    </div>
    <p class="text-muted mos-budget-chart-note">Year to date covers the {{quarterly ? 'quarters' : 'months'}} in the banner: the uploaded {{quarterly ? 'quarters' : 'months'}} up to the current {{quarterly ? 'quarter' : 'month'}}. Use the menu at the top right of a chart to print it or download it as an image.<span ng-if="quarterly"> A quarter that is still running shows only the actuals so far, against its whole projection.</span></p>
   </div>
  </div>
 </div>
 <div class="panel panel-default">
  <div class="panel-heading">Active Uploads</div>
  <div class="table-responsive">
   <table class="table table-striped table-bordered table-condensed">
    <thead><tr><th>Financial Year</th><th>Type</th><th>Period</th><th>Uploaded File</th><th>Uploaded At</th><th>Uploaded By</th><th>Rows</th><th>{{word}} TEU</th><th>{{word}} Revenue (USD)</th><th>{{word}} Cost (USD)</th><th>Actions</th></tr></thead>
    <tbody>
     <tr ng-repeat="status in statuses">
      <td>{{status.financialYear}}</td><td>{{status.uploadType == 'ADMIN' ? 'Admin cost' : 'Operation'}}<span ng-if="status.currencyCode" class="text-muted"> ({{status.currencyCode}})</span></td>
      <td>{{periodLabel(status)}}<div class="text-muted mos-budget-cover-note" ng-if="coverNote(status)">{{coverNote(status)}}</div></td>
      <td>{{status.uploadedFileName}}</td><td>{{status.uploadedAt | date:'dd-MMM-yyyy HH:mm'}}</td><td>{{status.uploadedBy}}</td>
      <td class="text-right">{{status.rowCount}}</td>
      <td class="text-right">{{status.uploadType == 'ADMIN' ? '-' : (status.budgetTeu | number:2)}}</td>
      <td class="text-right">{{status.uploadType == 'ADMIN' ? '-' : (status.budgetRevenue | number:2)}}</td>
      <td class="text-right">{{status.budgetCost | number:2}}</td>
      <td class="text-nowrap">
       <button class="btn btn-default btn-xs" type="button" ng-click="downloadUploadedFile(status)" title="{{status.fileStored ? 'Download the file that was uploaded' : 'Uploaded before files were kept: downloads a copy rebuilt from the saved rows'}}"><i class="fa fa-download"></i> Download</button>
       <button class="btn btn-default btn-xs" type="button" ng-if="can('UP')" ng-click="reupload(status)" title="Select a corrected file to replace this upload"><i class="fa fa-upload"></i> Re-upload</button>
       <button class="btn btn-danger btn-xs" type="button" ng-if="can('D')" ng-click="deleteUpload(status)" ng-disabled="deleting"><i class="fa fa-trash"></i> Delete</button>
      </td>
     </tr>
     <tr ng-if="statuses.length == 0"><td colspan="11" class="text-center">No active {{word.toLowerCase()}} upload found for this financial year.</td></tr>
    </tbody>
   </table>
  </div>
 </div>
</div>
