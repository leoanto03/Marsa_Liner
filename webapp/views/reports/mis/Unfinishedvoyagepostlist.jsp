<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="storageInvoiceReportForm">
				<div class="row" style="padding-right: 51px";>
					<div class="col-sm-12 col-md-12 col-lg-12"
						>

						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> Closing Date <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<!-- <div class="input-group input-append date"
											> -->
										<!-- 	<input type="text" class="form-control " name="closeDate" ng-change="closedatechange(unfinised.closeDate)"
												id="closeDate" ng-model="unfinised.closeDate"  
												placeholder='dd/mm/yyyy' /> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span> -->
											<ng-bs3-datepicker ng-model="unfinised.closeDate" ng-change="closedatechange(unfinised.closeDate)"
											 name="closeDate" id="closeDate" friendly-name="From Date"
											id="closeDate" name="closeDate" validation="required" />
										<!-- </div> -->
									</div>
								</div>

<!-- <div class="form-group">
										<label class="col-md-5 control-label"> Company <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="companyList"
												ng-model="unfinised.company"
												property="unfinised.company" id="company_id"
												object="company" name="company_id" validation="required"
												friendly-name="Company" form-name="purchaseInvoiceForm"></selectivity>
										</div>
										</div> -->

							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
			<div class="form-group">
										<label class="col-md-5 control-label"> Company <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="companyList"
												ng-model="unfinised.company"
												property="unfinised.company" id="company_id"
												object="company" name="company_id" validation="required"
												friendly-name="Company" form-name="purchaseInvoiceForm"></selectivity>
										</div>
										</div>
						
								
							</fieldset>
						</div>
						
					<!-- 	<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
							
							<div class="form-group">
      <label class="control-label col-md-5"> Year
			           <span style="color: red;">*</span>
			          </label>
			          <div class="col-md-7" >
          <selectivity list="yearList"
										property="unfinised.year"
										ng-model="unfinised.year" id="year" name="year"
										validation="required" friendly-name="year"
										form-name="disbursementAccountForm"></selectivity>
			              </div>
         </div>
								
							</fieldset>
						</div> -->
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<button class="btn btn-success" ng-click="viewReportrevenue()">
		            	<i class="fa fa-search"></i>View Revenue
		           	</button>
		           			<button class="btn btn-success" ng-click="viewReportcost()">
		            	<i class="fa fa-search"></i>View Cost
		           	</button>
         <security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary"
								ng-click="exportunfinisedvoyagereportuf(unfinised)">
								<i class="fa fa-search"></i>Export Excel
							</button>
							</security:authorize>
					<%-- 		 <security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary"
								ng-click="exportunfinisedvoyagesummaryreport(unfinised)">
								<i class="fa fa-search"></i>Summary/Export Excel
							</button>
							</security:authorize> --%>
							<button class="btn btn-info" type="reset" class="btn btn-success"
								ng-click="formreset()">
								<i class="fa fa-undo"> </i>Reset
							</button>
							<a id="excelExportunfinised" style="display: none"
								ng-href={{unfinised.filePath}} download={{unfinised.fileName}}></a>
								<a id="excelExportunfinisedsummary" style="display: none"
								ng-href={{unfinised.filePath}} download={{unfinised.fileName}}></a>

							</button>
						</div>
					</div>
				</div>
				
				<div class="row">
							<div class="col-xs-12">
								<div id="jqgrid">
									<table id="opExpensesGridrevenue"></table>
									<div id="opExpensesPage"></div>
								</div>
							</div>
						</div>
						
						<div class="row" >
							<div class="col-xs-12">
								<div id="jqgrid">
									<table id="opExpensesGridcost"></table>
									<div id="opExpensesPage"></div>
								</div>
							</div>
						</div>
						
						<div class="col-md-12 " style="text-align:center" ng-if="rev && !cost">
						<button class="btn btn-success" ng-click="saverevenue()">
		            	<i class="fa fa-search"></i>Post Revenue
		           	</button>
		           	</div>
		           	
		           	<div class="col-md-12 center" style="text-align:center" ng-if="!rev && cost">
						<button class="btn btn-success" ng-click="savecost()">
		            	<i class="fa fa-search"></i>Post Cost
		           	</button>
		           	</div>
		           	
		           	
				
				   <%--    <div class="panel panel-default panel-default-list" ng-if="revandcost" st-table="displayedCollection" st-safe-src="searchList" >
  <%@include file="/views/layout/panel-headerrev.jsp"%>
	<div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
                                            
         	                                 <th class="sorting width_12" st-sort="company">VOYAGE</th>
											<th class="sorting width_12" st-sort="pol">POL</th>
											<th class="sorting width_12" st-sort="pod">POD</th>
											<th class="sorting width_12" st-sort="sailingdate">SAILING DATE</th>
											<th class="sorting width_12" st-sort="revenuebilled">REVENUE BILLED</th>
											<th class="sorting width_12" st-sort="podarrivaldate">POD ARRIVAL DATE</th>
										  <th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="noofdays">No of Days during the month</th>
										  <th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="noofdays">No of Days during the year</th>
											<th class="sorting width_12" st-sort="totaldays">Total Days</th>
											<th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="averagerate">Revenue for the CM</th>
										  <th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="averagerate">Revenue for the CY</th>
											<th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="averagerate">Unbilled Revenue for the CM</th>
											<th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="averagerate">Unbilled Revenue for the CY</th>
											<th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="averagerate">Revenue for the NM</th>
											<th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="averagerate">Revenue for the NY</th>
										    <th class="sorting width_12" ng-if="unfinised.month=='1'" st-sort="averagerate">Unbilled Revenue for the NM</th>
											<th class="sorting width_12" ng-if="unfinised.month=='2'" st-sort="averagerate">Unbilled Revenue for the NY</th>
											<th class="sorting width_12" st-sort="averagerate">Acutal Completed date</th>
											
											
											
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objrev in displayedCollection">
                                            
											<td >{{objrev.voyage_id}}</td>
											<td >{{objrev.pol}}</td>
											<td >{{objrev.pod}}</td>
											<td >{{objrev.sailing_dt}}</td>
											<td >{{objrev.sumrev}}</td>
											<td >{{objrev.pod_eta}}</td>
											<td >{{objrev.cy_duration_in_days}}</td>
											<td >{{objrev.duration_in_days}}</td>
											<td >{{objrev.sumcyrev}}</td>
											<td >{{objrev.sumcyunbill}}</td>
											<td >{{objrev.sumnyrev}}</td>
											<td >{{objrev.nyunbill}}</td>
											<td >{{objrev.voyage_completion_dt}}</td>
											
											  
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6" class="text-center">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
</div> --%>

  

			</form>
		</div>
		
	</div>
</div>


