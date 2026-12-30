<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
	       <form class="form-horizontal" name="profitLossSearchForm">
		        <div class="row">
		    	   <div class="col-sm-12 col-md-12 col-lg-12">			         
			        	 <div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset>																
								<div class="form-group"
												ng-init="loanAndAdvances.category='loan'">
												<label class="col-md-4 control-label">Category<span
													style="color: red;">*</span></label>
												<div class="radio radio-inline">
													<label class="i-checks"> <input type="radio"
														class="" name="category" value="loan"
														ng-model="loanAndAdvances.category" ng-click="showLoanAdvCategory();"> <i></i> Loan
													</label>
												</div>
												<div class="radio radio-inline">
													<label class="i-checks"> <input type="radio"
														class="" name="category" value="advance"
														ng-model="loanAndAdvances.category" ng-click="showLoanAdvCategory();"> <i></i>
														Advance
													</label>
												</div>
												<div class="radio radio-inline">
													<label class="i-checks"> <input type="radio"
														class="" name="category" value="customer"
														ng-model="loanAndAdvances.category" ng-click="showCustSupp();"> <i></i>
														Customer
													</label>
												</div>
												<div class="radio radio-inline">
													<label class="i-checks"> <input type="radio"
														class="" name="category" value="supplier"
														ng-model="loanAndAdvances.category" ng-click="showSupplier();"> <i></i>
														Supplier
													</label>
												</div>
											</div>
								
							</fieldset>
						</div>						
					</div>
					
					
					 <div class="col-sm-12 col-md-12 col-lg-12" id="deptEmp">
					 <div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset><br>
						<div class="form-group">
									<label class="col-md-4 control-label"> Department
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-2">
										<selectivity list="departmentList" property="loanAndAdvances.department" id="department" object="departmentCode"></selectivity>
									</div>									
						</div><br>
						<div class="form-group">
									<label class="col-md-4 control-label"> Employee Name
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-2">
										<selectivity list="employeeList" property="loanAndAdvances.employee" id="employee" ></selectivity>										
									</div>									
						</div>
						</fieldset>
					</div>									
					 </div>	
					 
					 <div class="col-sm-12 col-md-12 col-lg-12" id="acctHd">
					 <div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset><br>
						<div class="form-group">
									<label class="col-md-4 control-label"> Customer Name
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-2">
										<selectivity list="customerList" property="loanAndAdvances.customer" id="customer" object="customer"></selectivity>
									</div>									
						</div><br>						
						</fieldset>
					</div>									
					 </div>
					 
					 <div class="col-sm-12 col-md-12 col-lg-12" id="supplierDropDn">
					 <div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset><br>
						<div class="form-group">
									<label class="col-md-4 control-label"> Supplier Name
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-2">
										<selectivity list="supplierList" property="loanAndAdvances.supplier" id="supplier" object="supplier"></selectivity>
									</div>									
						</div><br>						
						</fieldset>
					</div>									
					 </div>	
					 			
	        	</div>
	        	<a id="PLExport" stype="display:none"
						href="filePath/ProfitAndLoss.xls"
						download="ProfitAndLoss.xls"></a>
		        <div class="form-actions">
		         <div class="row">
		          <div class="col-md-12 ">
		          <security:authorize access="hasRole('${form_code}_${view}')">
		           <button class="btn btn-success" ng-click="viewLoanAndAdvances()">
		            <i class="fa fa-search"></i>View Report
		           </button>
		           </security:authorize>
		            <!-- <button class="btn btn-primary" ng-click="exportPLExcel()">
            			<i class="fa fa-search">Export Excel</i>
           				</button> -->
		           <button class="btn btn-info" type="reset" class="btn btn-success">
		            <i class="fa fa-undo"></i>Reset
		           </button>
		          </div>
		         </div>
		        </div>
		       <div class="row" id="laGrid">
		       		<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10" id="jqgrid">
						<table id="plReportGrid"></table>
						<div id="plReportGridPage"></div>
					</div>	
		       </div>
		       
		       <div class="row" id="suppGrid">
		       		<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10" id="jqgrid">
						<table id="plSupplierGrid"></table>
						<div id="plSupplierGridPage"></div>
					</div>	
		       </div>
		       
		       <div class="row" id="custGrid">
		       		<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10" id="jqgrid">
						<table id="plCustomerGrid"></table>
						<div id="plCustomerGridPage"></div>
					</div>	
		       </div>
	    	</form>
	    </div> <!-- /panel-body -->
	</div> <!-- /panel-default -->
   </div> <!-- /wrapper-md -->
   


