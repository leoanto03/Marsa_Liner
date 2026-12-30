<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
 			<div class="panel panel-default panel-default-form">
  				<%@include file="/views/layout/panel-header-form.jsp"%>
  				<div class="panel-body">
    			<form name="trialBalanceForm" class="form-horizontal" >
    			<div class="row">
					     	<div class="col-sm-12 col-md-12 col-lg-12">
					     		<div class="col-sm-4 col-md-4 col-lg-4">
									<fieldset>
										<div class="form-group">
	             							<label for="inputPassword" class="control-label col-md-5">From Date
	             							</label>
	            								<div class="col-md-7">
	             									<div class="input-group input-append date" id="cra_fromDate">
	                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
	                									ng-model="custRateAvailData.fromDate" name="fromDate" id="txtFromDate">
			           									 <span class="input-group-addon add-on">
	                        								<span class="glyphicon glyphicon-calendar"></span>
	                    								 </span>
	        									     </div>
	            								</div>
	           							</div>
									</fieldset>
								</div>
								<div class="col-sm-4 col-md-4 col-lg-4">
										<fieldset>
											<div class="form-group">
		             							<label for="inputPassword" class="control-label col-md-5">To Date
		             							</label>
		            								<div class="col-md-7">
		             									<div class="input-group input-append date" id="cra_toDate">
		                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
		                									ng-model="custRateAvailData.toDate" name="toDate" id="txtToDate">
				           									 <span class="input-group-addon add-on">
		                        								<span class="glyphicon glyphicon-calendar"></span>
		                    								 </span>
		        									     </div>
		            								</div>
		           							</div>
		           					</fieldset>
								</div>
					     	</div>
					     	<div class="col-sm-12 col-md-12 col-lg-12">
					     		<div class="col-sm-4 col-md-4 col-lg-4">
									<fieldset>
										<div class="form-group">
											<label class="col-md-5 control-label"> Customer</label>
											<div class="col-md-7">
												<selectivity list="customerList" property="custRateAvailData.customerCode" id="companyCode" object="companyCode"></selectivity>
												
												 <!-- <select id="txtCompanyCode" multiple="multiple" name="multiselect[]" ng-model="generalLedger.objCompanyCodes"
												 ng-options="option.text for option in companyList" data-dropdownmultiselect>    
												   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
												   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
												</select> -->
											</div>
										</div>
									</fieldset>
								</div>
								<div class="col-sm-4 col-md-4 col-lg-4">
									<fieldset>
										<div class="form-group">
											<label class="col-md-5 control-label"> POL</label>
											<div class="col-md-7">
												<selectivity list="polList" property="custRateAvailData.polCode" id="txtPolCode"></selectivity>
												
												 <!-- <select id="txtCompanyCode" multiple="multiple" name="multiselect[]" ng-model="generalLedger.objCompanyCodes"
												 ng-options="option.text for option in companyList" data-dropdownmultiselect>    
												   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
												   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
												</select> -->
											</div>
										</div>
									</fieldset>
								</div>
								<div class="col-sm-4 col-md-4 col-lg-4">
									<fieldset>
										<div class="form-group">
											<label class="col-md-5 control-label"> POD</label>
											<div class="col-md-7">
												<selectivity list="podList" property="custRateAvailData.podCode" id="txtPodCode"></selectivity>
												
												 <!-- <select id="txtCompanyCode" multiple="multiple" name="multiselect[]" ng-model="generalLedger.objCompanyCodes"
												 ng-options="option.text for option in companyList" data-dropdownmultiselect>    
												   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
												   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
												</select> -->
											</div>
										</div>
									</fieldset>
								</div>
					     	</div>
					</div>
						<a id="CRAExport" style="display:none"
						href="filePath/CustomerRateAvailability.xls"
						download="CustomerRateAvailability.xls"></a>
						<!-- Form Action -->
						<div class="form-actions">
					         <div class="row">
						          <div class="col-md-12 ">
						           <security:authorize access="hasRole('${form_code}_${view}')">
           							<button class="btn btn-success" ng-click="generateCRAReport()">
            								<i class="fa fa-search"></i>Generate
           							</button>
           							</security:authorize>
           							<security:authorize access="hasRole('${form_code}_${export}')">
						          	<button class="btn btn-primary" ng-click="exportCRAExcel()">
            								<i class="fa fa-download"> </i>Export Excel
           							</button>
           							</security:authorize>
         						 </div>
        						 </div>
       					</div>
         				<br>
         				<div class="row" st-table="displayedCollection" st-safe-src="rowCollection">
         					<div class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm" >
								<fieldset class="width_100">
								<table  class="table table-striped b-t b-light table-hover dataTable no-footer">
									<thead class="dataTables-Main-Head">
										<tr>
											<th class="width_15 text-center"
												data-ng-repeat="key in rowCollectionTHead">{{key.keyTitle}}</th>
										</tr>
	
									</thead>
									<tbody>
										<tr data-ng-repeat="reportObj in displayedCollection">										
											<td class="width_15 padding-number-align text-left" 
												data-ng-repeat="(key,value) in reportObj" ng-if="key=='CUSTOMER'"><span>{{value}}</span>
											</td>
											<td class="width_15 padding-number-align text-center" 
												data-ng-repeat="(key,value) in reportObj" ng-if="key!='CUSTOMER'"><span>{{value}}</span>
											</td>
										</tr>
									</tbody>
								</table>
								</fieldset>
							</div> <!-- /table-respensive -->
							 
							<footer class="panel-footer">
						    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						   </footer>
         				</div>	
					     	

					</form>
				</div> <!-- /panel-body -->
			</div> <!-- /panel-default -->
		</div>
	</div>
</div>