<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
<head>
<style>
.main_head{
background-color: #7E7EB8 !important;
color: white;
padding: 10px 15px;
border-bottom: 1px solid transparent;
border-radius: 2px 2px 0 0;
}
.data-table {
margin-bottom: 7px !important;
}
</style>
</head>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
	       <form class="form-horizontal" name="profitLossSearchForm">
		        <div class="row">
			     
						<div class="col-sm-6 col-md-3 col-lg-3">
						 <fieldset>
								<div class="form-group">
										<label class="col-md-5 control-label"> Company Group
										</label>
										<div class="col-md-7">
										<selectivity list="companyGroupList" ng-model="pl.groupid"
					             property="pl.groupid" id="groupid"  object="groupid"  name="groupid"
					              friendly-name="Company" form-name="profitLossSearchForm"></selectivity>
											<!-- <selectivity list="companyList" property="soa.companyCode" id="companyCode" object="companyCode" validation="required" friendly-name="Company" form-name="trialBalanceForm"></selectivity> -->
										</div>
								</div>
							</fieldset>
						</div>
						
			        	 <div class="col-sm-6 col-md-3 col-lg-3">
			        	 <input type="hidden" id="companyCode" value="${user.companyCode}">
							<fieldset>
							
							<div class="form-group">
										<label class="col-md-5 control-label"> Company
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											
											 <select id="txtCompanyCode" multiple="multiple" name="multiselect[]" ng-model="companyCodes"
											 ng-options="option.id as option.text for option in companyList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								
							</fieldset>
						</div>
						<div class="col-sm-6 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
								<label for="inputPassword" class="control-label col-md-5">From Date
										<span style="color: red;">*</span></label>
										<div class="col-md-7">
												<div class="input-group input-append date" id="pl_fromDate">
			   									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
			   									ng-model="pl.fromDate" name="fromDate" id="fromDate">
												 <span class="input-group-addon add-on">
			           								<span class="glyphicon glyphicon-calendar"></span>
			       								 </span>
							     				</div>
										</div>
								</div>
								
							</fieldset>
						</div>

					<!-- To Date -->
					<div class="col-sm-6 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">

								<label for="inputPassword" class="control-label col-md-5">To
									Date <span style="color: red;">*</span>
								</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="pl_toDate">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="pl.toDate" name="toDate"
											id="toDate"> <span class="input-group-addon add-on">
											<span class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-6 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label"> Currency
								</label>
								<div class="col-md-7">
									<select id="txtCurrency" class="form-control input-sm"
										ng-model="pl.currency">
										<option value="USD">USD</option>
										<option value="AED">AED</option>
									</select>
								</div>
							</div>
						</fieldset>
					</div>

					<!-- SECOND LINE : Vessel & Voyage -->
					<!-- <div class="row">
					
					    Vessel
					    <div class="col-sm-6 col-md-5 col-lg-3">
					        <fieldset>
					            <div class="form-group">
					                <label class="col-md-5 control-label">Vessel</label>
					                <div class="col-md-7">
					                    <select
					                        ng-model="pl.vslCode"
					                        multiple="multiple"
					                        id="vesselListDropdown"
					                        name="vesselList"
					                        ng-options="option.id as option.text for option in vesselList">
					                    </select>
					                </div>
					            </div>
					        </fieldset>
					    </div>
					
					    Voyage
					    <div class="col-sm-6 col-md-5 col-lg-3">
					        <fieldset>
					            <div class="form-group">
					                <label class="control-label col-md-5">
					                    Voyage <span style="color:red">*</span>
					                </label>
					                <div class="col-md-7">
					                    <select
					                        ng-model="pl.vygCode"
					                        multiple="multiple"
					                        id="voyageListDropdown"
					                        name="voyageList"
					                        ng-options="option.id as option.text for option in voyageList">
					                    </select>
					                </div>
					            </div>
					        </fieldset>
					    </div>
					
					</div> -->
										
					
				</div>				
	        	
	        	 <a id="PLExport" stype="display:none"
						href="filePath/ProfitAndLoss.xls"
						download="ProfitAndLoss.xls"></a>
						 <a id="PLExportVoyage" style="display: none"
					ng-href="filePath/{{exportExcelVoyageFilename}}"
					download="{{exportExcelVoyageFilename}}"> </a> 


				<div class="form-actions">
		         <div class="row">
		          <div class="col-md-12 ">
		          <security:authorize access="hasRole('${form_code}_${view}')">
		           <button class="btn btn-success" ng-click="viewProfitLossNew()" ng-disabled="pl.profitcheck">
		            <i class="fa fa-search"></i>View Report
		           </button>
		           </security:authorize>
		           <security:authorize access="hasRole('${form_code}_${export}')">
		            <button class="btn btn-primary" ng-click="exportPLExcel()" ng-disabled="pl.profitexcheck">
            			<i class="fa fa-search"></i>Export Excel
           				</button>
           				</security:authorize>
           				 <!-- <button class="btn btn-primary" ng-click="exportExcelVoyage()" ng-disabled="pl.profitexcheck">
            			<i class="fa fa-search"></i>Export Excel-Voyage
           				</button> -->
		           <button class="btn btn-info" type="reset" class="btn btn-success">
		            <i class="fa fa-undo"></i>Reset
		           </button>
		          </div>
		         </div>
		        </div>
		       <!-- <div class="row">
		       		<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10" id="jqgrid">
						<table id="plReportGrid"></table>
						<div id="plReportGridPage"></div>
					</div>	
		       </div> -->
		        <div class="main_head  bold toggleBlock-currsor text-center fontSize16 " > PROFIT AND LOSS</div>
		        <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr><th class="text-center width_50" style="background: #8C8CB5 !important;">Particulars</th>
		        <th class="text-center width_50" ng-if="!malaysia" style="background: #8C8CB5 !important;">Amount (USD)</th>
		        <th class="text-center width_50" ng-if="malaysia" style="background: #8C8CB5 !important;">Amount (MYR)</th>
		        </tr>
		        </thead>
		        </table>
		        <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr ng-click="toggleBlock('sales-record')"><th class=" width_50">Sales (Revenue) - ( A )</th>
		        <th class="text-center width_50 text-right">{{profitLoss.dSalesRevenueTotal | number:2}}</th></tr>
		        </thead>
		        <tbody id="sales-record">
							<tr  ng-repeat="(trIndex, row) in profitLoss.lSalesRevenue">
							
								<td class="sorting "><a ng-click="AccountClick(row.accountHeadName)">
								<span tooltip="test" style="color: black" data-toggle="tooltip" title="Click to here view ledger"
											class="tool-tip-span">{{row.accountHeadName}}
											</span>
								 </a> 
								</td>
								<td class="sorting text-right">{{row.amount  | number:2}} 
								</td> </a>
								
							</tr>
						</tbody>
		        </table>
		          <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr ng-click="toggleBlock('cos-record')"><th class=" width_50">Cost of Sales - ( B )</th>
		        <th class="text-center width_50 text-right">{{profitLoss.dCostOfSalesTotal | number:2}}</th></tr>
		        </thead>
		        <tbody id="cos-record">
							<tr  ng-repeat="(trIndex, row) in profitLoss.lCostOfSales">
								<td class="sorting "><a ng-click="AccountClick(row.accountHeadName)">
								<span tooltip="test" style="color: black" data-toggle="tooltip" title="Click to here view ledger"
											class="tool-tip-span">{{row.accountHeadName}}
											</span>
								 </a>  
								</td>
								<td class="sorting text-right">{{row.amount  | number:2}} 
								</td>
								
							</tr>
						</tbody>
		        </table>
		      
		         <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		           <tr  class="main_head"><th class="text-center width_50 " style="background:#D37878 !important">Gross Profit : C= (A+B)</th>
		           <th class="text-center width_50 text-right" style="background: #D37878 !important">{{profitLoss.dSalesRevenueTotal + profitLoss.dCostOfSalesTotal | number:2}}</th></tr>
		        </thead>
		        </table>
				
				 <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr ng-click="toggleBlock('oi-record')"><th class=" width_50">Other Income - ( D )</th>
		        <th class="text-center width_50 text-right">{{profitLoss.dOtherIncome | number:2}}</th></tr>
		        </thead>
		        <tbody id="oi-record">
							<tr  ng-repeat="(trIndex, row) in profitLoss.lOtherIncome">
								<td class="sorting "><a ng-click="AccountClick(row.accountHeadName)">
								<span tooltip="test" style="color: black" data-toggle="tooltip" title="Click to here view ledger"
											class="tool-tip-span">{{row.accountHeadName}}
											</span>
								 </a>  
								</td>
								<td class="sorting text-right">{{row.amount  | number:2}} 
								</td>
								
							</tr>
						</tbody>
		        </table>
		        
		         <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr ng-click="toggleBlock('ae-record')"><th class=" width_50">Administrative Expenses - ( E )</th>
		        <th class="text-center width_50 text-right">{{profitLoss.dAdminExpense | number:2}}</th></tr>
		        </thead>
		        <tbody id="ae-record">
							<tr  ng-repeat="(trIndex, row) in profitLoss.lAdminExpense">
								<td class="sorting "><a ng-click="AccountClick(row.accountHeadName)">
								<span tooltip="test" style="color: black" data-toggle="tooltip" title="Click to here view ledger"
											class="tool-tip-span">{{row.accountHeadName}}
											</span>
								 </a> 
								</td>
								<td class="sorting text-right">{{row.amount  | number:2}} 
								</td>
								
							</tr>
						</tbody>
		        </table>
		        
		         <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr ng-click="toggleBlock('oe-record')"><th class=" width_50">Other Expenses - ( F )</th>
		        <th class="text-center width_50 text-right">{{profitLoss.dOtherExpense | number:2}}</th></tr>
		        </thead>
		        <tbody id="oe-record">
							<tr  ng-repeat="(trIndex, row) in profitLoss.lOtherExpense">
								<td class="sorting "><a ng-click="AccountClick(row.accountHeadName)">
								<span tooltip="test" style="color: black" data-toggle="tooltip" title="Click to here view ledger"
											class="tool-tip-span">{{row.accountHeadName}}
											</span>
								 </a> 
								</td>
								<td class="sorting text-right">{{row.amount  | number:2}} 
								</td>
								
							</tr>
						</tbody>
		        </table>
		        
		         <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr ng-click="toggleBlock('fc-record')"><th class=" width_50">Finance Costs - ( G )</th>
		        <th class="text-center width_50 text-right">{{profitLoss.dFinanceCost | number:2}}</th></tr>
		        </thead>
		        <tbody id="fc-record">
							<tr  ng-repeat="(trIndex, row) in profitLoss.lFinanceCost">
								<td class="sorting "><a ng-click="AccountClick(row.accountHeadName)">
								<span tooltip="test" style="color: black" data-toggle="tooltip" title="Click to here view ledger"
											class="tool-tip-span">{{row.accountHeadName}}
											</span>
								 </a> 
								</td>
								<td class="sorting text-right">{{row.amount  | number:2}} 
								</td>
								
							</tr>
						</tbody>
		        </table>
		        
		        <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		           <tr  class="main_head"><th class="text-center width_50 " style="background: #D37878 !important;">Profit of The Year H =( C+D+E+F+G ) </th>
		           <th class="text-center width_50 text-right" style="background: #D37878 !important;">
		           {{(profitLoss.dSalesRevenueTotal + profitLoss.dCostOfSalesTotal)+(profitLoss.dOtherIncome)+(profitLoss.dAdminExpense)+(profitLoss.dOtherExpense)+(profitLoss.dFinanceCost) | number:2}}</th></tr>
		        </thead>
		        </table>
	    	</form>
	    </div> <!-- /panel-body -->
	</div> <!-- /panel-default -->
   </div> <!-- /wrapper-md -->
   


