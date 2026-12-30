<%@ taglib prefix="security"
 uri="http://www.springframework.org/security/tags"%>
<style>


.level_class2 {
	background: #6ca5ee;
	color: #fff;
	font-size: 15px;
	font-weight: bold;
}

.level_class1, .level_class1:hover {
	background: #e58b90;
	color: #fff;
	font-size: 15px;
	font-weight: bold;
}
.dp .multiselect 
{
  width: 318px;

}

.level_class3 {
	background: #79c07c;
	color: #fff;
	font-size: 15px;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="wrapper-md">
   <div class="panel panel-default panel-default-form">
    <%@include file="/views/layout/panel-header-form.jsp"%>
    <div class="panel-body" style = "background: url('../img/www.jpg') no-repeat top left;">
     <form name="summaryObjensesForm" class="form-horizontal">
      <div class="row">
       <div class="col-sm-12 col-md-4 col-lg-6">
                <div class="form-group">
          <label class="col-md-5 control-label">
            <b>Task</b>
          </label>
           <div class="col-md-7  dp">
           <selectivity list="tasklist"
            property="wwwreport.task" id="task"
            object="task"></selectivity>
       <!--    <select id="taskid" multiple="multiple"  name="task" ng-model="wwwreport.ltask" 
      ng-options="option.text for option in tasklist" data-dropdownmultiselect>    
        <option data-ng-repeat="option in tasklist" value="{{gettaskId(option)}}" data-ng-bind-template="{{option.task}}"></option> -->
     </select>  
          </div>  
         </div>
         <div class="form-group">
          <label class="control-label col-md-5"><b>From Date</b>
           </label>
          <div class="col-md-7">
           <ng-bs3-datepicker data-ng-model="wwwreport.fromDate"
            date-format="DD/MM/YYYY" id="sch_start_date" />
          </div>
         </div>
       </div>
       <div class="col-sm-12 col-md-4 col-lg-6">
        <fieldset>
          <div class="form-group">
          <label class="col-md-5 control-label">
          <b> Person In Charge</b>
          </label>
          <div class="col-md-7">
           <selectivity list="employeeList"
            property="wwwreport.userId" id="userId"
            object="userId"></selectivity>
          </div>
         </div>     
        </fieldset>
       </div>
       <div class="col-sm-12 col-md-4 col-lg-6">
        <fieldset>
         <div class="form-group">
          <label  class="control-label col-md-5"><b>Voyage
           </b> </label>
          <div class="col-md-7">
            <selectivity list="voyageList"
            property="wwwreport.voyageNo" id="voyageNo"
            object="userId"></selectivity>
         </div>
         </div>
        </fieldset>
       </div>
          <div class="col-sm-12 col-md-4 col-lg-6">
        <fieldset>
         <div class="form-group">
          <label  class="control-label col-md-5"><b>
          To Date</b> </label>
          <div class="col-md-7">
           <ng-bs3-datepicker data-ng-model="wwwreport.toDate"
            date-format="DD/MM/YYYY" id="sch_start_date" />
          </div>
         </div>
        </fieldset>
       </div> 
      </div>
      <a id="TBExport" style="display: none"
       href="assets/excelDocument/summaryPerformanceReport.xls"
       download="summaryPerformanceReport.xls"></a>
      <!-- Form Action -->
      <div class="form-actions">
       <div class="row">
        <div class="col-md-12 ">
    
          <button class="btn btn-success" type="button"
           ng-click="onSearch(wwwreport)">
           <i class="fa fa-search"> </i>
           View Report
          </button>
                    <button class="btn btn-success" type="button"
           ng-click="timeline(wwwreport)">
           <i class="fa fa-search"> </i>
         Define Timeline
          </button>
                    <button id="exportXl" class="btn btn-primary"
           data-ng-click="excel();"
           type="button">
           <i class="fa fa-print"></i> Export Excel
          </button>
          </button>
         <%-- <security:authorize access="hasRole('${form_code}_${export}')"> --%>
     <!--     <button type="button" class="btn btn-primary"
          ng-click="timeline()">
          <i class="fa fa-download"> </i>
          Export Excel
         </button> -->
         <%-- </security:authorize> --%>
         <button class="btn btn-info" type="reset" type="button"
          class="btn btn-success" ng-click="formreset()">
          <i class="fa fa-undo"> </i>
          Reset
         </button>
        </div>
       </div>
      </div>
      <br>
      <div class="panel panel-default panel-default-list" st-table="displayedCollection" >
       <div class="panel-body float-left padding-0" style="width: 100%; height: 400px; overflow-y: scroll ;overflow-x: scroll">
        <div class="table-responsive " >
         <br>
         <table  
          class="table table-striped table-hover dataTable no-footer" style="background:url('img/www.jpg');" >
          <thead class="dataTables-Main-Head" >
           <tr>
            <th class="width_5 sorting">S.no</th>
            <th class="width_10 sorting ">Sailing Date</th>
            <th class="width_10 sorting">Voyage No</th>
            <th class="width_10 sorting">Voyage By</th>
            <th class="width_10 sorting">Voyage Dt</th>
            <th class="width_10 sorting">Booking No</th>
            <th class="width_10 sorting">Booking Created By</th>
            <th class="width_10 sorting">Booking Date</th>
            <th class="width_10 sorting">Loading No</th>
            <th class="width_10 sorting">Loading By</th>
            <th class="width_10 sorting">Loading Date</th>
            <th class="width_10 sorting">Quotation No</th>
            <th class="width_10 sorting">Quotation By</th>
            <th class="width_10 sorting">Quotation Date</th>
            <th class="width_10 sorting">Invoice No</th>
            <th class="width_10 sorting">Invoice By</th>
            <th class="width_10 sorting">Invoice Date</th>
            <th class="width_10 sorting">RCC By</th>
            <th class="width_10 sorting">RCC Date</th>
            <th class="width_10 sorting">Voucher No</th>
            <th class="width_10 sorting">Voucher By</th>
            <th class="width_10 sorting">Voucher Date</th>
                      <th class="width_10 sorting">First Port By</th>
                                <th class="width_10 sorting">First Port Date</th>
                        <th class="width_10 sorting">Last Port By</th>
                                <th class="width_10 sorting">Last Port Date</th>
                                           <th class="width_10 sorting">SOA Sent By</th>
                                <th class="width_10 sorting">SOA Sent Date</th>
                                    <th class="width_10 sorting">Estimate Approved By</th>
                                        <th class="width_10 sorting">Estimate Approved Date</th>
           </tr>
          </thead>
          <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
           st-table="displayedCollection" ng-repeat="actualVoyage in WWWReportList">
            <td class="width_5">{{$index+1}}</td>
            <td class="width_10 sorting " st-sort = "">{{actualVoyage.sailingDate}}</td>
            <td class="width_20 sorting " st-sort = "">{{actualVoyage.voyageNo}}</td>
            <td class="width_10 sorting " st-sort = "">{{actualVoyage.voyageBy}}</td>
            <td class="width_10 sorting " st-sort = "">{{actualVoyage.voyageDt}}</td>
            <td class="width_10 sorting " st-sort = "">{{actualVoyage.bookingNo}}</td>
          <td class="width_10 sorting " st-sort = "">{{actualVoyage.bookingCreatedBy}}</td>
            <td class="width_10 sorting " st-sort = "">{{actualVoyage.bookingCreatedDt}}</td>
             <td class="width_10 sorting " st-sort = "">{{actualVoyage.loadedNo}}</td>
             <td class="width_10 sorting " st-sort = "">{{actualVoyage.loadedBy}}</td>
              <td class="width_10 sorting " st-sort = "">{{actualVoyage.loadedDate}}</td>
                <td class="width_10 sorting " st-sort = "">{{actualVoyage.quotationNo}}</td>
                        <td class="width_10 sorting " st-sort = "">{{actualVoyage.quotationCreatedBy}}</td>
                 <td class="width_10 sorting " st-sort = "">{{actualVoyage.quotationDt}}</td>
        
                <td class="width_10 sorting " st-sort = "">{{actualVoyage.invoiceNo}}</td>
                               <td class="width_10 sorting " st-sort = "">{{actualVoyage.invoiceby}}</td>
                 <td class="width_10 sorting " st-sort = "">{{actualVoyage.invoiceDt}}</td>
             <td class="width_10 sorting " st-sort = "">{{actualVoyage.rccCreatedBy}}</td>
                  <td class="width_10 sorting " st-sort = "">{{actualVoyage.rccDate}}</td>
          
                     <td class="width_10 sorting " st-sort = "">{{actualVoyage.voucherNo}}</td>
                          <td class="width_10 sorting " st-sort = "">{{actualVoyage.voucherBy}}</td>
                      <td class="width_10 sorting " st-sort = "">{{actualVoyage.voucherDt}}</td>
                  
                          <td class="width_10 sorting " st-sort = "">{{actualVoyage.firstPortBy}}</td>
                          <td class="width_10 sorting " st-sort = "">{{actualVoyage.firstPortDate}}</td>
                           <td class="width_10 sorting " st-sort = "">{{actualVoyage.lastPortBy}}</td>
                             <td class="width_10 sorting " st-sort = "">{{actualVoyage.lastPortDate}}</td>
                              <td class="width_10 sorting " st-sort = "">{{actualVoyage.soaBy}}</td>
                               <td class="width_10 sorting " st-sort = "">{{actualVoyage.soaDate}}</td>
                                       <td class="width_10 sorting " st-sort = "">{{actualVoyage.estimateApprovedBy}}</td>
                                        <td class="width_10 sorting " st-sort = "">{{actualVoyage.estimateApprovedOn}}</td>
                   
                
           </tr>
          </tbody>
         </table>
        </div>
        	<%-- 	<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer> --%>
       </div>
      </div>
     </form>
    </div>
    <!-- /panel-body -->
   </div>
   <!-- /panel-default -->
  </div>
 </div>
</div>