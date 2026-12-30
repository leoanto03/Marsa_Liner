<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
 			<div class="panel panel-default panel-default-form">
  				<%@include file="/views/layout/panel-header-form.jsp"%>
  					<input type="hidden" value="${form_code}" id="form_code_id">
  				<div class="panel-body">
    			<form name="trialBalanceForm" class="form-horizontal" >
   <%--  			<div class="row">
					     	<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
									<input type="hidden" id="companyCode" value="${user.companyCode}">
										<label class="col-md-5 control-label"> Company
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											 <selectivity list="companyList" property="generalLedger.companyCode" id="companyCode" object="companyCode"></selectivity>
											
											<!--  <select id="txtCompanyCode" multiple="multiple" name="multiselect[]" ng-model="generalLedger.objCompanyCodes"
											 ng-options="option.text for option in companyList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select> -->
										</div>
									</div>
								</fieldset>
							</div>
					     	
					
					     	<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-5">From Date
             							<span style="color: red;">*</span></label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="gl_fromDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="generalLedger.fromDate" name="fromDate" id="fromDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-5">To Date
             							<span style="color: red;">*</span></label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="gl_toDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="generalLedger.toDate" name="toDate" id="toDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>
           					</fieldset>
						</div>
						
						<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Group Code
										</label>
										<div class="col-md-7">
											<select id="txtGroupCode" multiple="multiple" name="multiselect[]" ng-model="generalLedger.objGroupCodes"
											 ng-options="option.text for option in groupHeadList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
						</div>
						
						
						<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Sub group 
										</label>
										<div class="col-md-7">
											<selectivity list="subGroupList" property="generalLedger.subGroupCode" id="subGroupCode" object="subGroupCode"></selectivity>
										</div>
									</div>
								</fieldset>
						</div>
						
						<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Main Account
										</label>
										<div class="col-md-7">
											<selectivity list="accountHeadList" property="generalLedger.mainAccountCode" id="accountHeadCode" object="accountHeadCode"></selectivity>
										</div>
									</div>
								</fieldset>
						</div>
						
						 <div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Sub Account
										</label>
										<div class="col-md-7">
											<selectivity list="subAccountCodeList" property="generalLedger.subAccountCode" id="subAccountCode" object="subAccountCode"></selectivity>
										</div>
									</div>
								</fieldset>
						</div> 
						
						<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Activity type
										</label>
										<div class="col-md-7">
											<selectivity list="activitytypelist" property="generalLedger.activityCode" id="activityCode" object="activityCode"></selectivity>
										</div>
									</div>
								</fieldset>
						</div> 
						
						
														 <div class="col-sm-12 col-md-4 col-lg-4">
								
								
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label">Selection Based
											On</label>
										<div class="col-md-7">
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="generalLedger.type"
													value="VSL" name="intercompgroup"> <i></i> Vessel
												</label>
											</div>
											<div class="radio  radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="generalLedger.type"
													value="SER" name="intercompgroup"> <i></i> Service
												</label>
											</div>
											<div class="radio  radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="generalLedger.type"
													value="VOY" name="intercompgroup"> <i></i> Voyage
												</label>
											</div>
										</div>
									</div>
 								</fieldset> 
 								</div>
 								<div class="col-sm-12 col-md-4 col-lg-4">
 								
 								<fieldset> 
									<div class="form-group" ng-if="generalLedger.type === 'VSL'&&generalLedger.activityCode==''">
										<label class="col-md-5 control-label"> Vessel </label>
										<div class="col-md-7">
											<selectivity list="vesselList"
												property="generalLedger.vesselCode" id="vesselCode"></selectivity>
												
												
										</div>
									</div>
									<div class="form-group" ng-if="generalLedger.type === 'VSL'&&generalLedger.activityCode!=''">
										<label class="col-md-5 control-label"> Vessel </label>
										<div class="col-md-7">
											<selectivity list="vesselactivityList"
												property="generalLedger.vesselCode" id="vesselCode"></selectivity>
												
												
										</div>
									</div>
									<div class="form-group" ng-if="generalLedger.type === 'SER'&&generalLedger.activityCode==''">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-7">
											<selectivity list="serviceList"
												property="generalLedger.sectorCode" id="sectorCode"></selectivity>
										</div>
									</div>
									
									<div class="form-group" ng-if="generalLedger.type === 'SER'&&generalLedger.activityCode!=''">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-7">
											<selectivity list="serviceactivityList"
												property="generalLedger.sectorCode" id="sectorCode"></selectivity>
										</div>
									</div>
									<div class="form-group" ng-if="generalLedger.type === 'VOY'&&generalLedger.activityCode==''">
										<label class="col-md-5 control-label"> Voyage </label>
										<div class="col-md-7">
											<selectivity list=voyageList property="generalLedger.voyageCode"
												id="voyageCode"></selectivity>
										</div>
									</div>
									
									<div class="form-group" ng-if="generalLedger.type === 'VOY'&&generalLedger.activityCode!=''">
										<label class="col-md-5 control-label"> Voyage </label>
										<div class="col-md-7">
											<selectivity list=voyageactivityList property="generalLedger.voyageCode"
												id="voyageCode"></selectivity>
										</div>
									</div>
									
									
									
									
								</fieldset>
								</div>
						
						
						<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
								<label class="col-md-5 control-label">Ledger Seq No</label>
								<div class="col-md-7">

									<input type="number" class="form-control input-sm"
										name="ledgerNo" id="ledgerNo" ng-model="generalLedger.ledgerNo" />
								</div>
							</div>
      							</fieldset>
						</div> 
					
				</div> --%>
						<a id="GLAccountExport" style="display: none" ng-href="{{ 'filePath/' + exportedFileName }}"
							download="{{ exportedFileName }}"></a>
						<a id="GLExport" stype="display:none"
						href="filePath/GeneralLedger.xlsx"
						download="GeneralLedger.xlsx"></a>
						<!-- Form Action -->
						<div class="form-actions">
					         <div class="row">
						          <div class="col-md-12 ">
						          		 <security:authorize access="hasRole('${form_code}_${view}')">
           							<button class="btn btn-success" ng-click="viewGeneralLedgerReport()">
            								<i class="fa fa-search"></i>View Report
           							</button>
           							</security:authorize>
           							
           							
           							<button class="btn btn-primary" ng-click="exportGeneralLedgerExcelOP()">
            								<i class="fa fa-search"></i>Export Excel
           							</button>
           							  
           							                
                                	<security:authorize access="hasRole('${form_code}_${export}')">
                                    <button class="btn btn-primary" ng-click="exportGeneralLedgerExcel()">
                                      <i class="fa fa-search"></i>Export Excel By Account Head
                                    </button>
                                    </security:authorize> 
                                    
                                    <security:authorize access="hasRole('${form_code}_${export}')">
                                    <button class="btn btn-primary" ng-click="exportTransactionLevelExcel()">
                                      <i class="fa fa-search"></i>Export with Op Balance
                                    </button>
                                    </security:authorize> 
                                    
                                    <security:authorize access="hasRole('${form_code}_${export}')">
                                    <button class="btn btn-primary" ng-click="generateLedgerSeqExcel()">
                                      <i class="fa fa-search"></i>Export Excel By Ledger Seq No
                                    </button>
                                    </security:authorize> 
                                    
                                    <a id="GLSeqExport" stype="display:none"
						href="filePath/GLSequenceBasedReport.xlsx"
						download="GLSequenceBasedReport.xlsx"></a>
                              
                              
                                 	<!-- <button class="btn btn-success" class="btn btn-success" ng-click="printLedger()">
						            Print
						           </button> -->
						           
						           				           
						           
   <button class="btn btn-danger" ng-click="cancel()" type="button"><i class="fa fa-close"></i>
	            Cancel
	           	</button>
						           
						          </div>
        						 </div>
       					</div>
         				<br>
         				
    
    
      <div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection">

						<p ng-if="generalLedger.subAccountCode" style="padding-left: 15px">
							<b>Sub Account Code:</b> {{ generalLedger.subAccountCode }} - {{subAcctname}}
						</p>

						<!-- Account balance in each of the three amounts -->
						<table class="table table-bordered" width="100%" role="grid">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="borderclass">Amount In</th>
									<th class="borderclass text-right">Opening Balance</th>
									<th class="borderclass text-right">Debit</th>
									<th class="borderclass text-right">Credit</th>
									<th class="borderclass text-right">Closing Balance</th>
								</tr>
							</thead>
							<tbody ng-repeat="acc in displayedCollection">
								<tr class="active">
									<th colspan="5" class="borderclass">{{acc.accountHeadCode}} - {{acc.accountHeadName}}</th>
								</tr>
									<tr class="info">
										<td class="borderclass"><b>TC</b> (Transaction Currency)</td>
										<td class="borderclass text-right">{{acc.openingBalanceTC | number:2}}</td>
										<td class="borderclass text-right">{{acc.tcDebit | number:2}}</td>
										<td class="borderclass text-right">{{acc.tcCredit | number:2}}</td>
										<td class="borderclass text-right"><b>{{acc.currentTCBalance | number:2}}</b></td>
									</tr>
									<tr class="success">
										<td class="borderclass"><b>Local Amount</b> (AED)</td>
										<td class="borderclass text-right">{{acc.localopeningbalance | number:2}}</td>
										<td class="borderclass text-right">{{acc.localbcdebit | number:2}}</td>
										<td class="borderclass text-right">{{acc.localbccredit | number:2}}</td>
										<td class="borderclass text-right"><b>{{acc.localcurrentbalance | number:2}}</b></td>
									</tr>
									<tr class="warning">
										<td class="borderclass"><b>BC</b> (USD)</td>
										<td class="borderclass text-right">{{acc.openingBalance | number:2}}</td>
										<td class="borderclass text-right">{{acc.bcDebit | number:2}}</td>
										<td class="borderclass text-right">{{acc.bcCredit | number:2}}</td>
										<td class="borderclass text-right"><b>{{acc.currentBalance | number:2}}</b></td>
									</tr>
							</tbody>
						</table>
						<p class="text-muted">Balance = Debit - Credit. A negative balance means the credits are higher.</p>

						<div class="table-responsive">
						<table class="table table-bordered" width="100%" role="grid">
							<thead>
								<tr class="active">
									<th rowspan="2" class="borderclass">Transaction No</th>
									<th rowspan="2" class="borderclass">Ledger Dt</th>
									<th rowspan="2" class="borderclass">Narration</th>
									<th rowspan="2" class="borderclass">SA Name</th>
									<th rowspan="2" class="borderclass">Currency</th>
									<th rowspan="2" class="borderclass text-right">Ex-Rate</th>
									<th colspan="2" class="borderclass text-center info">TC</th>
									<th colspan="2" class="borderclass text-center success">Local Amount (AED)</th>
									<th colspan="2" class="borderclass text-center warning">BC (USD)</th>
									<th rowspan="2" class="borderclass">Vessel</th>
									<th rowspan="2" class="borderclass">Voyage</th>
								</tr>
								<tr class="active">
									<th class="borderclass text-right info">Debit</th>
									<th class="borderclass text-right info">Credit</th>
									<th class="borderclass text-right success">Debit</th>
									<th class="borderclass text-right success">Credit</th>
									<th class="borderclass text-right warning">Debit</th>
									<th class="borderclass text-right warning">Credit</th>
								</tr>
							</thead>
							<tbody>
							<tr ng-repeat="row in lGeneralLedgerTransactionList">
								<td class="borderclass"><a class="gl-voucher-link cursor-pointer"
									ng-click="openVoucher(row.transactionNo)"
									title="Open voucher {{row.transactionNo}}"><span
										class="tool-tip-span">{{row.transactionNo}}</span></a></td>
								<td class="borderclass"><span class="tool-tip-span">{{row.ledgerDate}}</span></td>
								<td class="borderclass"><span class="tool-tip-span">{{row.narration}}</span></td>
								<td class="borderclass"><span class="tool-tip-span">{{row.subAccountName}}</span></td>
								<td class="borderclass"><span class="tool-tip-span">{{row.currency}}</span></td>
								<td class="borderclass text-right"><span class="tool-tip-span">{{row.exchangeRate}}</span></td>
								<td class="borderclass text-right info"><span class="tool-tip-span">{{row.tcDebit | number:2}}</span></td>
								<td class="borderclass text-right info"><span class="tool-tip-span">{{row.tcCredit | number:2}}</span></td>
								<td class="borderclass text-right success"><span class="tool-tip-span">{{row.aeddebit | number:2}}</span></td>
								<td class="borderclass text-right success"><span class="tool-tip-span">{{row.aedcredit | number:2}}</span></td>
								<td class="borderclass text-right warning"><span class="tool-tip-span">{{row.bcDebit | number:2}}</span></td>
								<td class="borderclass text-right warning"><span class="tool-tip-span">{{row.bcCredit | number:2}}</span></td>
								<td class="borderclass"><span class="tool-tip-span">{{row.vesselCode}}</span></td>
								<td class="borderclass"><span class="tool-tip-span">{{row.voyageCode}}</span></td>
							</tr>
							<tr ng-if="lGeneralLedgerTransactionList && !lGeneralLedgerTransactionList.length">
								<td colspan="14" class="borderclass text-center">No transactions from {{generalLedger.fromDate}} to {{generalLedger.toDate}}.</td>
							</tr>
							</tbody>
						</table>
						</div>
					</div>
				</div>
					     	

					</form>
				</div> <!-- /panel-body -->
			</div> <!-- /panel-default -->
		</div>
	</div>
</div>

