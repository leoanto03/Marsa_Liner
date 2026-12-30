<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
			<form class="form-horizontal" name="disbursementAccountForm"
				novalidate>
 				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Voyage <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list=voyageList property="agencyJob.voyage"
										name="voyage" id="voyage"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">Status <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="statusList1" property="agencyJob.status"
										id="status"  name="status"
										ng-model="agencyJob.status"></selectivity>	
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
						
						<div class="form-group">
								<label class="col-md-4 control-label">Job Type <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="jobTypeList"
										ng-model="agencyJob.jobType"
										property="agencyJob.jobType" id="jobType"
										name="jobType" ></selectivity>
								</div>
							</div>
							
							<div class="form-group">
							</div>
							
							
						</fieldset>
					</div>
				</div>
				
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" id="savebt" ng-model="savebt"
								type="button"
								ng-click="searchList()">
								
								 Search
							</button>

							<button class="btn btn-info" type="button" 
								ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
						</div>
					</div>
				</div> 
				<br>
  <%-- <security:authorize access="hasRole('${form_code}_${add}')">
    <button class="btn btn-sm btn-success" ng-click="addExpenseType()" >
      <span class="fa fa-plus">Add Expense Type</span>      
     </button>
     </security:authorize> --%>
  <div class="panel-body float-left padding-0">
  <!-- <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <span class="padding-left-10"> <a class="btn btn-success btn-sm" data-ng-click="helpVideo('Disbursement_Accounting_GFS','Disbursement Accounting Help')"> Help
        video </a>
      </span>
     </div>
    </div> -->
   <div class="table-responsive ">
    
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
       <th class="sorting width_5" st-sort="disbursemnetCode" ng-show="true">Job Code</th>
       <th class="sorting width_5" st-sort="disdisbursemnetDate1" ng-show="true">Job Date</th>
       <th class="sorting width_10" st-sort="disdisbursemnetDate1" ng-show="true">Job Type</th>
       <th class="sorting width_10" st-sort="disdisbursemnetDate1" ng-show="true">Job Name</th>
       <th class="sorting width_5" st-sort="voyageNo" ng-show="true">Vendor</th>
       <th class="sorting width_5" st-sort="voyageNo" ng-show="true">Rotation No</th>
       <th class="sorting width_5" st-sort="voyageNo" ng-show="true">Voyage</th>
       <th class="sorting width_5" st-sort="portCode" ng-show="true">Port</th>
       <th class="sorting width_5" st-sort="amountUsd" ng-show="true">Cost(USD)</th>
       <th class="sorting width_5" st-sort="amountUsd" ng-show="true">Revenue(USD)</th>
       <th class="sorting width_5" st-sort="amountUsd" ng-show="true">Pur. Inv</th>
       <th class="sorting width_5" st-sort="amountUsd" ng-show="true">Sales Inv</th>
       <th class="sorting width_5" st-sort="status" ng-show="true">Status</th>
       <th class="width_05">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="CompanyDetailsCollections in displayedCollection" data-ng-click="CheckboxSelect({{$index}})">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]" ng-model="CompanyDetailsCollections.selected"> <i></i>
       </label></td>
       <td ng-show="true"><a href="#/operations/agency/agencyJob/view/{{CompanyDetailsCollections.disbursemnetCode}}/true/view"> <span
         tooltip="{{CompanyDetailsCollections.disbursemnetCode}}" class="tool-tip-span font-blue">{{CompanyDetailsCollections.disbursemnetCode}}</span>
       </a></td>
         <td ng-show="true">{{CompanyDetailsCollections.disdisbursemnetDate}}</td>
          <td ng-show="true">{{CompanyDetailsCollections.jobType}}</td>
          <td ng-show="true">{{CompanyDetailsCollections.description}}</td>
        <td ng-show="true"> {{CompanyDetailsCollections.supplierName}}</td>
         <td ng-show="true">{{CompanyDetailsCollections.rotationNo}}</td>
       <td ng-show="true">{{CompanyDetailsCollections.voyageNo}}</td>
       <td ng-show="true">{{CompanyDetailsCollections.portCode}}</td>
       <td ng-show="true">{{CompanyDetailsCollections.amountLocal}}</td>
       <td ng-show="true">{{CompanyDetailsCollections.amountUsd}}</td>
        <td ng-show="true"><span
         tooltip="{{CompanyDetailsCollections.pinNo}}" class="tool-tip-span font-blue" data-ng-click="viewPin(CompanyDetailsCollections.pinNo)">{{CompanyDetailsCollections.pinNo}}</span></td>
       <td ng-show="true"><span
         tooltip="{{CompanyDetailsCollections.giNo}}" class="tool-tip-span font-blue" data-ng-click="viewGI(CompanyDetailsCollections.giNo)">{{CompanyDetailsCollections.giNo}}</span></td>
        <td ng-show="true">{{CompanyDetailsCollections.status}}</td>
       <td class=" td-actions text-left"><security:authorize access="hasRole('${form_code}_${modify}')">
         <span ng-if="CompanyDetailsCollections.status!='Approved' "> <i class="fa  fa-pencil text-success text"
          data-ng-click="edit(CompanyDetailsCollections)"></i>
         </span>
        </security:authorize>  <%--  <security:authorize access="hasRole('${form_code}_${approve}')">
                                  <span ng-if="CompanyDetailsCollections.status=='PENDING'">
                                    <i class="fa fa-check  text" data-ng-click="approve(CompanyDetailsCollections.disbursemnetCode)"></i>
                                   </span>
                                  </security:authorize>
                                  
                                  
                                  <span ng-if="CompanyDetailsCollections.status=='APPROVED'">
                                    <i class="fa fa-plus  text" data-ng-click="viewAllocation(CompanyDetailsCollections)"></i>
                                   </span> --%></td>
      </tr>
     </tbody>
    </table>
   </div>
   </form>
   </div>
   <footer class="panel-footer panel-footer-list">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
 </div>
</div>