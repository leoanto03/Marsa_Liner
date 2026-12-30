<div class="wrapper-md">
 <div class="panel panel-default panel-default-form" style="border: 0px solid Red">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <!--  <div class="panel-body"> -->
  <div class="panel-body">
   <form class="form-horizontal" name="insuranceClaimReportForm" role="form" novalidate method="post">
    <div class="row book-widget-row m-t-sm">
    <div class="col-md-6">
    <div class="form-group">
      <label class="col-sm-6 control-label text-right">From Date</label>
      <div class="col-sm-5">
   <ng-bs3-datepicker data-ng-model="insuranceClaimReport.fromDate"
       data-ng-change="checkDates(insuranceClaimReport.fromDate,insuranceClaimReport.toDate)" />
    </div>
    </div>
    </div>
      <div class="col-md-6">
    <div class="form-group">
      <label class="col-sm-4 control-label text-right">To Date</label>
      <div class="col-sm-5">
   <ng-bs3-datepicker data-ng-model="insuranceClaimReport.toDate"
       data-ng-change="checkDates(insuranceClaimReport.fromDate,insuranceClaimReport.toDate)" />
    </div>
    </div>
    </div>
    </div>
    
    </form>
    </div><div class="col-md-6"></div>
    </div>
   </div>
   <br>
   <div class="row">
    
   </div>
   <br>
   <br>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
         <button id="exportXl" type="submit" class="btn btn-primary btn-m" ng-click="exportData(insuranceClaimReportForm)">Export To Excel</button>
          <a id="tbPdfExport" stype="display:none" href="assets/excelDocument/insuranceClaimReport.xls" download="insuranceClaimReport.xls"></a>
      <!-- <button class="btn btn-danger" ng-click="redirectToState('app.insurance.claim.list')" type="button">
       <i class="fa fa-close"></i>
       Cancel
      </button> -->
     </div>
    </div>
   </div>
  </div>
 </div>
</div>