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
    <div class="panel-body">
     <form name="summaryObjensesForm" class="form-horizontal">
      <div class="row">
       <div class="col-sm-12 col-md-4 col-lg-6">
        <fieldset>
         <div class="form-group">
          <label class="col-md-5 control-label">Selection Based
           On</label>
          <div class="col-md-7">
           <div class="radio radio-inline">
            <label class="i-checks">
             <input type="radio" class="radiobox style-0"
              ng_model="summaryObj.type" value="VSL"
              name="intercompgroup">
             <i></i>
             Vessel
            </label>
           </div>
           <div class="radio  radio-inline">
            <label class="i-checks">
             <input type="radio" class="radiobox style-0"
              ng_model="summaryObj.type" value="SER"
              name="intercompgroup">
             <i></i>
             Service
            </label>
           </div>
           <div class="radio  radio-inline">
            <label class="i-checks">
             <input type="radio" class="radiobox style-0"
              ng_model="summaryObj.type" value="VOY"
              name="intercompgroup">
             <i></i>
             Voyage
            </label>
           </div>
          </div>
         </div>
        </fieldset>
       </div>
       <div class="col-sm-12 col-md-4 col-lg-6">
        <fieldset>
         <div class="form-group" ng-if="summaryObj.type === 'VSL'">
          <label class="col-md-5 control-label"> Vessel </label>
          <div class="col-md-7">
           <selectivity list="vesselList"
            property="summaryObj.vesselCode" id="vesselCode"></selectivity>
          </div>
         </div>
         <div class="form-group" ng-if="summaryObj.type === 'SER'">
          <label class="col-md-5 control-label"> Service </label>
          <div class="col-md-7">
           <selectivity list="serviceList"
            property="summaryObj.serviceCode" id="serviceCode"></selectivity>
          </div>
         </div>
         <div class="form-group" ng-if="summaryObj.type === 'VOY'">
          <label class="col-md-5 control-label"> Voyage </label>
          <div class="col-md-7">
           <selectivity list=voyageList property="summaryObj.voyageId"
            id="voyageId"></selectivity>
          </div>
         </div>
        </fieldset>
       </div>
       <div class="col-sm-12 col-md-4 col-lg-6">
        <fieldset>
         <div class="form-group">
          <label for="inputPassword" class="control-label col-md-5">From
           Date </label>
          <div class="col-md-7">
           <ng-bs3-datepicker data-ng-model="summaryObj.fromDate"
            date-format="DD/MM/YYYY" id="sch_start_date"/>
          </div>
         </div>
        </fieldset>
       </div>
       
       
       <div class="col-sm-12 col-md-4 col-lg-6">
        <fieldset>
         <div class="form-group">
          <label for="inputPassword" class="control-label col-md-5">To
           Date </label>
          <div class="col-md-7">
           <ng-bs3-datepicker data-ng-model="summaryObj.toDate"
            date-format="DD/MM/YYYY" id="sch_start_date" />
          </div>
         </div>
        </fieldset>
       </div>
       <div class="col-sm-12 col-md-4 col-lg-6">
        <fieldset>
         <div class="form-group">
          <label class="col-md-5 control-label">
           Company
           <!-- <span style="color: red;">*</span> -->
          </label>
          <div class="col-md-7">
           <selectivity list="companyList"
            property="summaryObj.companyCode" id="companyCode"
            object="companyCode"></selectivity>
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
         <security:authorize access="hasRole('${form_code}_${view}')">
          <button class="btn btn-success" type="button"
           ng-click="search()">
           <i class="fa fa-search"> </i>
           View Report
          </button>
         </security:authorize>
         <%-- <security:authorize access="hasRole('${form_code}_${export}')"> --%>
         <button type="button" class="btn btn-primary"
          ng-click="exportExcel()">
          <i class="fa fa-download"> </i>
          Export Excel
         </button>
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
      <div class="panel panel-default panel-default-list">
       <div class="panel-body float-left padding-0">
        <div class="table-responsive ">
         <label>
          <b> Date : {{summaryObj.today}}</b>
         </label>
         <br>
         <table
          class="table table-striped table-hover dataTable no-footer">
          <thead class="dataTables-Main-Head">
           <tr>
            <th class="width_5 sorting">S.no</th>
            <th class="width_15 sorting">Code</th>
            <th class="width_20 sorting">Description</th>
            <th class="width_10 sorting">Debit</th>
            <th class="width_10 sorting">Credit</th>
            <th class="width_10 sorting">Amount(USD)</th>
           </tr>
           <tr>
            <td colspan="6" class = "text-center" ng-if="income.length > 0 "><B>INCOME</B></td>
           </tr>
          </thead>
          <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
            ng-repeat="actualVoyage in income">
            <td class="width_5">{{$index+1}}</td>
            <td class="width_15">{{actualVoyage.accountNo}}</td>
            <td class="width_20 sorting ">{{actualVoyage.accountName}}</td>
            <td class="width_10 sorting ">{{actualVoyage.usdDebit | number:2}}</td>
            <td class="width_10 sorting ">{{actualVoyage.usdCredit | number:2}}</td>
            <td class="width_10 sorting ">{{actualVoyage.total | number:2}}</td>
           </tr>
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
            ng-if="income.length > 0">
            <td class="width_5"></td>
            <td class="width_15"></td>
            <td class="width_10 sorting font-bold">Total</td>
            <td class="width_10 sorting font-bold">{{IsumOfDebit | number:2}}</td>
            <td class="width_10 sorting font-bold">{{IsumOfCredit | number:2}}</td>
            <td class="width_20 sorting font-bold">{{IsumOfTotal | number:2}}</td>
           </tr>
          </tbody>
          <tbody class="dataTables-Main-Body">
           <tr>
            <td colspan="6" ng-if="expense.length > 0 " class = "text-center"><B>EXPENSES</B></td>
           </tr>
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
            ng-repeat="actualVoyage in expense">
            <td class="width_5">{{$index+1}}</td>
            <td class="width_15">{{actualVoyage.accountNo}}</td>
            <td class="width_20 sorting ">{{actualVoyage.accountName}}</td>
            <td class="width_10 sorting ">{{actualVoyage.usdDebit | number:2}}</td>
            <td class="width_10 sorting ">{{actualVoyage.usdCredit | number:2}}</td>
            <td class="width_10 sorting ">{{actualVoyage.total | number:2}}</td>
           </tr>
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
            ng-if="expense.length > 0">
            <td class="width_5"></td>
            <td class="width_15"></td>
            <td class="width_10 sorting font-bold">Total</td>
            <td class="width_10 sorting font-bold">{{EsumOfDebit | number:2}}</td>
            <td class="width_10 sorting font-bold">{{EsumOfCredit | number:2}}</td>
            <td class="width_20 sorting font-bold">{{EsumOfTotal | number:2}}</td>
           </tr>
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
            ng-if="income.length == 0">
            <td>
             <B>No Records Found for Income</B>
            </td>
           </tr>
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
            ng-if="expense.length == 0">
            <td>
             <B>No Records Found for Expense</B>
            </td>
           </tr>
           <tr>
            <td colspan="5" class="width_10 sorting font-bold"  >Grand Total</td>
            <td class="width_10 sorting font-bold">
             {{summaryObj.grandtotal | number:2}}</td>
           </tr>
          </tbody>
         </table>
        </div>
        <%-- 		<footer class="panel-footer panel-footer-list">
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