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
										
										<div class="form-group">
									<label class="control-label col-md-5"> Month<span
										style="color: red;">*</span>
									</label>
								<!-- 	<div class="col-md-7">
										<div class="input-group input-append date"
											>
											<input type="text" class="form-control " name="closeDate" ng-change="closedatechange(unfinised.closeDate)"
												id="closeDate" ng-model="unfinised.closeDate"  
												placeholder='dd/mm/yyyy' /> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
											<ng-bs3-datepicker ng-model="unfinised.closeDate" ng-change="closedatechange(unfinised.closeDate)"
											 name="closeDate" id="closeDate" friendly-name="From Date"
											id="closeDate" name="closeDate" validation="required" />
										</div>
											    
									</div> -->
									
									 <div class="col-md-7" >
         <selectivity list="monthList"
										property="unfinised.month"
										ng-model="unfinised.month" ng-blur="monyerchange(unfinised.month)" name="month"
										validation="required" friendly-name="Month"
										form-name="disbursementAccountForm"></selectivity>
			              </div>
								</div>
								
							

							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
				<!-- 			<div class="form-group">
      <label class="control-label col-md-5"> Month/Year
			           <span style="color: red;">*</span>
			          </label>
			          <div class="col-md-7" >
         <selectivity list="monthList"
										property="unfinised.month"
										ng-model="unfinised.month" ng-blur="monyerchange(unfinised.month)" name="month"
										validation="required" friendly-name="Month"
										form-name="disbursementAccountForm"></selectivity>
			              </div>
         </div> -->
         
         	<div class="form-group">
									<label class="control-label col-md-5"> Till Date <span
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
											<ng-bs3-datepicker ng-model="unfinised.tillDate" ng-change="closedatechange(unfinised.tillDate)"
											 name="closeDate" id="closeDate" friendly-name="From Date"
											id="closeDate" name="closeDate" validation="required" />
										<!-- </div> -->
									</div>
								</div>
								
										<div class="form-group">
      <label class="control-label col-md-5">Year
			           <span style="color: red;">*</span>
			          </label>
			          <div class="col-md-7" >
         <selectivity list="yearList"
										property="unfinised.year"
										ng-model="unfinised.year" ng-blur="monyerchange(unfinised.year)" name="month"
										validation="required" friendly-name="Month"
										form-name="disbursementAccountForm"></selectivity>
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
							<button class="btn btn-success" ng-click="viewReportincome()">
		            	<i class="fa fa-search"></i>Income
		           	</button>
		           	
		      <button class="btn btn-success" ng-click="viewReportexpense()">
		            	<i class="fa fa-search"></i>Expense
		           	</button>
		           	  <security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary"
								ng-click="exportunfinisedvoyagereport(unfinised)">
								<i class="fa fa-search"></i>Export Excel
							</button>
							</security:authorize>
       
						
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
						
						<div class="row">
							<div class="col-xs-12">
								<div id="jqgrid">
									<table id="opExpensesGridcost"></table>
									<div id="opExpensesPage"></div>
								</div>
							</div>
						</div>
				
				   <div class="col-md-12" style="text-align:center" ng-if="rev">
						<button class="btn btn-success"  ng-click="saverevenue()">
		            	<i class="fa fa-search"></i>Post Income
		           	</button>
		           	</div>
		           	
		           	<div class="col-md-12" style="text-align:center" ng-if="cost">
						<button class="btn btn-success"  ng-click="savecost()">
		            	<i class="fa fa-search"></i>Post Expense
		           	</button>
		           	</div>

  

			</form>
		</div>
		
	</div>
</div>



