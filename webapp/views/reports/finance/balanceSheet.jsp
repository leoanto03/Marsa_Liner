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
			<div class="wrapper-md">
	 			<div class="panel panel-default panel-default-form">
	  				<%@include file="/views/layout/panel-header-form.jsp"%>
	  				<input type="hidden" value="${form_code}" id="form_code_id">
	  				
	      <div class="panel-body">
       <form class="form-horizontal" name="balanceSheet.earchForm">
	        <div class="row">
	         	<!-- <div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label"> Company
								<span style="color: red;">*</span>
							</label>
							<div class="col-md-7">
								<selectivity list="companyList" property="balanceSheet.company" id="company" object="companyCode"></selectivity>
							</div>
						</div>
					</fieldset>
				</div> -->
				
					<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
								<input type="hidden" id="companyCode" value="${user.companyCode}">
									<div class="form-group">
										<label class="col-md-5 control-label"> Company Group
										</label>
										<div class="col-md-7">
											
											<selectivity list="companyGroupList" ng-model="balanceSheet.groupid"
					             property="balanceSheet.groupid" id="groupid"  object="groupid"  name="groupid"
					              friendly-name="Company" form-name="profitLossSearchForm"></selectivity>
										</div>
									</div>
								</fieldset>
					</div>
				<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
								<input type="hidden" id="companyCode" value="${user.companyCode}">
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
					
				
        	 <div class="col-sm-12 col-md-3 col-lg-3">
				<fieldset>
					<div class="form-group">
							<label for="inputPassword" class="control-label col-md-5">To Date
							<span style="color: red;">*</span></label>
							<div class="col-md-7">
									<div class="input-group input-append date" id="bs_toDate">
   									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
   									ng-model="balanceSheet.toDate" name="toDate" id="toDate">
									 <span class="input-group-addon add-on">
           								<span class="glyphicon glyphicon-calendar"></span>
       								 </span>
				     				</div>
							</div>
					</div>
				</fieldset>
			</div>
			<div class="col-sm-12 col-md-3 col-lg-3">
				<fieldset>
					<div class="form-group">
						<label class="col-md-5 control-label"> Currency
						</label>
						<div class="col-md-7">
							<select id="txtCurrency" class="form-control input-sm"
								ng-model="balanceSheet.currency">
								<option value="USD">USD</option>
								<option value="AED">AED</option>
							</select>
						</div>
					</div>
				</fieldset>
			</div>
			<a id="BSExport" stype="display:none"
						href="filePath/BalanceSheet.xls"
						download="BalanceSheet.xls"></a>
			<div class="col-sm-10 col-md-3 col-lg-3">
				<fieldset>
					<div class="form-group">
						 <security:authorize access="hasRole('${form_code}_${add}')">
						<button class="btn btn-success" type="submit"
			             class="btn btn-success" data-ng-click="generateBalanceSheetReportNew()" ng-disabled="balanceSheet.balcheck">
			             Generate</button>
			             </security:authorize>
			              <security:authorize access="hasRole('${form_code}_${export}')">
			             <button class="btn btn-primary" ng-click="exportBSExcel()" ng-disabled="balanceSheet.balexpcheck">
            			<i class="fa fa-search"></i>Export Excel
           				</button>
           				</security:authorize>
					</div>
				</fieldset>
			</div>
						
        </div>
        <br>
      <div class="span12" >
			
			 <div class="main_head  bold toggleBlock-currsor text-center fontSize16 " > BALANCE SHEET  </div>
		        <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr><th class="text-center width_50" style="background: #8C8CB5 !important;">Current Liablities </th><th style="background: #8C8CB5 !important;"></th></tr>
		        <tr><th class="text-center width_50"  style="background: #8C8CB5 !important;">Non-Current Assets</th><th style="background: #8C8CB5 !important;"></th></tr>
		        </thead>
		        </table>
		        <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr ng-click="toggleBlock('vsl-record')"><th class=" width_50">Vessels and Equipment - ( A )</th>
		        <th class="text-center width_50 text-right">{{balanceSheet.dVesselEquipment | number:2}}</th></tr>
		        </thead>
		        <tbody id="vsl-record">
							<tr  ng-repeat="(trIndex, row) in balanceSheet.lVesselEquipment">
								<td class="sorting ">
								<a ng-click="AccountClick(row.accountHeadName)">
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
		        <tr ng-click="toggleBlock('invs-record')"><th class=" width_50">Investment - ( B )</th>
		        <th class="text-center width_50 text-right">{{balanceSheet.dInvestment | number:2}}</th></tr>
		        </thead>
		        <tbody id="invs-record">
							<tr  ng-repeat="(trIndex, row) in balanceSheet.lInvestment">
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
		           <tr  class="main_head"><th class="text-center width_50 " style="background:#D37878 !important">TOTAL C= A+B</th>
		           <th class="text-center width_50 text-right" style="background: #D37878 !important">{{balanceSheet.dVesselEquipment + balanceSheet.dInvestment | number:2}}</th></tr>
		        </thead>
		        </table>
		         <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr><th class="text-center width_50" style="background: #8C8CB5 !important;">Current Assets</th><th style="background: #8C8CB5 !important;"></th></tr>
		        </thead>
		        </table>
		        
		         <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr ng-click="toggleBlock('invn-record')"><th class=" width_50">Inventories - ( D )</th>
		        <th class="text-center width_50 text-right">{{balanceSheet.dInventories | number:2}}</th></tr>
		        </thead>
		        <tbody id="invn-record">
							<tr  ng-repeat="(trIndex, row) in balanceSheet.lInventories">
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
		        <tr ng-click="toggleBlock('arp-record')"><th class=" width_50">Accounts Receivables and Prepayments - ( E )</th>
		        <th class="text-center width_50 text-right">{{balanceSheet.dAccountReceivable | number:2}}</th></tr>
		        </thead>
		        <tbody id="arp-record">
							<tr  ng-repeat="(trIndex, row) in balanceSheet.lAccountReceivable">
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
		        <tr ng-click="toggleBlock('bbc-record')"><th class=" width_50">Bank Balances and Cash - ( F )</th>
		        <th class="text-center width_50 text-right">{{balanceSheet.dBankAndCashBalances | number:2}}</th></tr>
		        </thead>
		        <tbody id="bbc-record">
							<tr  ng-repeat="(trIndex, row) in balanceSheet.lBankAndCashBalances">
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
		           <tr  class="main_head"><th class="text-center width_50 " style="background:#D37878 !important">TOTAL G= D+E+F</th>
		           <th class="text-center width_50 text-right" style="background: #D37878 !important">{{(balanceSheet.dInventories + balanceSheet.dAccountReceivable + balanceSheet.dBankAndCashBalances) | number:2}}</th></tr>
		        </thead>
		        </table>
		        
		         <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		           <tr  class="main_head"><th class="text-center width_50 " style="background:#D37878 !important">TOTAL ASSET (C+G)</th>
		           <th class="text-center width_50 text-right" style="background: #D37878 !important">{{(balanceSheet.dVesselEquipment + balanceSheet.dInvestment)+(balanceSheet.dInventories + balanceSheet.dAccountReceivable + balanceSheet.dBankAndCashBalances) | number:2}}</th></tr>
		        </thead>
		        </table>
		        
		         <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr ng-click="toggleBlock('share-record')"><th class=" width_50"> Share Capital - ( A )</th>
		        <th class="text-center width_50 text-right">{{balanceSheet.dShareCapital | number:2}}</th></tr>
		        </thead>
		        <tbody id="share-record">
							<tr  ng-repeat="(trIndex, row) in balanceSheet.lShareCapital">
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
		        <tr ng-click="toggleBlock('sr-record')"><th class=" width_50">Statutory Reserve - ( B )</th>
		        <th class="text-center width_50 text-right">{{balanceSheet.dStatutoryReserve | number:2}}</th></tr>
		        </thead>
		        <tbody id="sr-record">
							<tr  ng-repeat="(trIndex, row) in balanceSheet.lStatutoryReserve">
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
		        <tr ng-click="toggleBlock('re-record')"><th class=" width_50">Retained Earnings - ( C )</th>
		        <th class="text-center width_50 text-right">{{balanceSheet.dRetainedEarnings | number:2}}</th></tr>
		        </thead>
		        <tbody id="re-record">
							<tr  ng-repeat="(trIndex, row) in balanceSheet.lRetainedEarnings">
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
		        <tr ng-click="toggleBlock('pa-record')"><th class=" width_50">Partners Account - ( D )</th>
		        <th class="text-center width_50 text-right">{{balanceSheet.dPartnerAccount | number:2}}</th></tr>
		        </thead>
		        <tbody id="pa-record">
							<tr  ng-repeat="(trIndex, row) in balanceSheet.lPartnerAccount">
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
		        <tr ng-click="toggleBlock('sha-record')"><th class=" width_50">Shareholders Account - ( E )</th>
		        <th class="text-center width_50 text-right">{{balanceSheet.dShareholderAccount | number:2}}</th></tr>
		        </thead>
		        <tbody id="sha-record">
							<tr  ng-repeat="(trIndex, row) in balanceSheet.lShareholderAccount">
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
		           <tr  class="main_head"><th class="text-center width_50 " style="background:#D37878 !important">TOTAL EQUITY F = (A+B+C+D+E)</th>
		           <th class="text-center width_50 text-right" style="background: #D37878 !important">
		           {{balanceSheet.dShareCapital + balanceSheet.dStatutoryReserve + balanceSheet.dRetainedEarnings + balanceSheet.dPartnerAccount + balanceSheet.dShareholderAccount | number:2}}</th></tr>
		        </thead>
		        </table>
		        
		         <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr ng-click="toggleBlock('lfb-record')"><th class=" width_50">Loan Facility From Bank - ( G)</th>
		        <th class="text-center width_50 text-right">{{balanceSheet.dLoanFacility | number:2}}</th></tr>
		        </thead>
		        <tbody id="lfb-record">
							<tr  ng-repeat="(trIndex, row) in balanceSheet.lLoanFacility">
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
		        <tr ng-click="toggleBlock('eosb-record')"><th class=" width_50">Employees End of Service Benefit - ( H )</th>
		        <th class="text-center width_50 text-right">{{balanceSheet.dEmployeeBenefit | number:2}}</th></tr>
		        </thead>
		        <tbody id="eosb-record">
							<tr  ng-repeat="(trIndex, row) in balanceSheet.lEmployeeBenefit">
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
		           <tr  class="main_head"><th class="text-center width_50 " style="background:#D37878 !important">NON CURRENT LIABLITIES I = (G + H)</th>
		           <th class="text-center width_50 text-right" style="background: #D37878 !important">{{balanceSheet.dLoanFacility + balanceSheet.dEmployeeBenefit | number:2}}</th></tr>
		        </thead>
		        </table>
		        
		        
		         <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		        <tr ng-click="toggleBlock('apa-record')"><th class=" width_50"> Accounts Payable and Accruals - J</th>
		        <th class="text-center width_50 text-right">{{balanceSheet.dAccountPayable | number:2}}</th></tr>
		        </thead>
		        <tbody id="apa-record">
							<tr  ng-repeat="(trIndex, row) in balanceSheet.lAccountPayable">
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
		           <tr  class="main_head"><th class="text-center width_50 " style="background:#D37878 !important">Total K = J </th>
		           <th class="text-center width_50 text-right" style="background: #D37878 !important">{{balanceSheet.dAccountPayable | number:2}}</th></tr>
		        </thead>
		        </table>
		        
		        <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		           <tr  class="main_head"><th class="text-center width_50 " style="background:#D37878 !important">Total Liablity L = (I + K) </th>
		           <th class="text-center width_50 text-right" style="background: #D37878 !important">{{balanceSheet.dLoanFacility + balanceSheet.dEmployeeBenefit + balanceSheet.dAccountPayable | number:2}}</th></tr>
		        </thead>
		        </table>
		        
		        <table class="table table-striped table-hover data-table no-footer">
		        <thead class="dataTables-Main-Head">
		           <tr  class="main_head"><th class="text-center width_50 " style="background:#D37878 !important">TOTAL EQUITY AND LIABILITIES : ( F + L ) </th>
		           <th class="text-center width_50 text-right" style="background: #D37878 !important">{{(balanceSheet.dShareCapital + balanceSheet.dStatutoryReserve + balanceSheet.dRetainedEarnings + balanceSheet.dPartnerAccount + balanceSheet.dShareholderAccount)
		           +(balanceSheet.dLoanFacility + balanceSheet.dEmployeeBenefit + balanceSheet.dAccountPayable) | number:2}}</th></tr>
		        </thead>
		        </table>
		        
		</div>
       </form>
      </div>
     </div>
    </div>
  </div>
</div>
