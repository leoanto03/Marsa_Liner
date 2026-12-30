<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
 			<div class="panel panel-default panel-default-form">

  				 <%@include file="/views/layout/panel-header-form.jsp"%>
    	<input type="hidden" value="${form_code}" id="form_code_id">
  				<div class="panel-body">
    			<form name="trialBalanceForm" class="form-horizontal" >
    			<div class="row">
    			
    						<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Type
										</label>
										<div class="col-md-7">
											<selectivity list="CategoryList" property="categoryType" id="categoryType" object="categoryType"></selectivity>
										</div>
									</div>
									<div class="form-group">
						            <label class="col-md-5 control-label">From Date</label>
						            <div class="col-md-7">
							             <div class="input-group input-append date" id="soaFromDate">
								          <input type="text" class="form-control input-sm" name="From Date" id="txtFromDate"
								          data-ng-model="soa.fromDate" placeholder='dd/mm/yyyy' />
								          <span class="input-group-addon add-on">
								           <span class="glyphicon glyphicon-calendar"></span>
								          </span>
								        </div>
						            </div>
						           </div>
						
						<div class="form-group">
										<label class="col-md-5 control-label"> Payer
										</label>
										<div class="col-md-7">
											<selectivity list="payerList" property="soa.payerCode" id="subAccountCode" object="subAccountCode"></selectivity>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-5 control-label">Vessel</label>
										<div class="col-md-7">
											<selectivity ng-if="vesselList.length > 0" list="vesselList"
												property="soa.vesselId" id="vesselId"> </selectivity>
										</div>
									</div>


								</fieldset>
							</div>
							
					     	<div class="col-sm-12 col-md-4 col-lg-4" >
								<fieldset>
									<div class="form-group" ng-if="!isPayementCentre">
										<label class="col-md-5 control-label"> Company
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
									<!-- 	<selectivity list="companyList" ng-model="soa.companyCode"
					             property="soa.companyCode" id="companyCode"  object="companyCode"  name="companyCode"
					             validation="required" friendly-name="Company" form-name="trialBalanceForm"></selectivity> -->
 
 <select id="txtCompanyCode" multiple="multiple" name="multiselect[]" ng-model="soa.companyCodes"
											 ng-options="option.id as option.text for option in companyList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}" form-name="trialBalanceForm"></option>
											</select>
 									
										</div>
									</div>
									<div class="form-group">
						            <label class="col-md-5 control-label">To Date</label>
						            <div class="col-md-7">
							             <div class="input-group input-append date" id="soaToDate">
								          <input type="text" class="form-control input-sm" name="To Date" id="txtToDate"
								          data-ng-model="soa.toDate" placeholder='dd/mm/yyyy' />
								          <span class="input-group-addon add-on">
								           <span class="glyphicon glyphicon-calendar"></span>
								          </span>
								        </div>
						            </div>
						           </div>
						           <div class="form-group">
										<label class="col-md-5 control-label"> Invoice Amount </label>
										<div class="col-md-7">
											<div class="checkbox">
												<label class="i-checks"> <input type="checkbox"
												id="isActive" class="checkbox style-0" name="Active"
												ng-model="soa.isInvoiceAmount" /> <i></i>
											</label>
											</div>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-5 control-label">Voyage</label>
										<div class="col-md-7">
											<selectivity list="voyageList" property="soa.voyageNo"
												id="voyage"></selectivity>
										</div>

									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-4" ng-if="isPayementCentre">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Payment centre
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
										<selectivity list="paymentList" ng-model="soa.paymentCode"
					             property="soa.paymentCode" id="paymentCode"  object="paymentCode"  name="paymentCode"
					             validation="required" friendly-name="Payment centre" form-name="trialBalanceForm"></selectivity>
											<!-- <selectivity list="paymentList" property="soa.paymentCode" id="paymentCode" object="paymentCode" validation="required" friendly-name="Payment Centre" form-name="trialBalanceForm"></selectivity> -->
										</div>
									</div>
								</fieldset>
							</div>
					     	
						
						<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
								<div class="form-group">
										<!-- Agent logins (employee_master.sa_right='Y') get the single option Agent, locked. Everyone else gets Agent / Principal / Both. -->
											<label class="col-md-5 control-label">User Type</label>
											<div class="col-md-7" ng-if="agentUi.show">
												<select class="form-control input-sm" ng-model="agentUi.userType"
													ng-disabled="!agentUi.canSwitch" ng-change="onUserTypeChange()"
													ng-options="o.id as o.text for o in agentUi.options">
												</select>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-5 control-label">Agent Group</label>
											<div class="col-md-7" ng-if="agentUi.show">
												<select class="form-control input-sm" ng-model="agentUi.group"
													ng-disabled="!agentUi.canSwitch || agentUi.userType !== 'AGENT'" ng-change="syncAgentCode()"
													ng-options="g.id as g.text for g in agentUi.groups">
													<option value="">All Agent Groups</option>
												</select>
												<!-- members of the chosen group (for an agent login: their own name) -->
												<div class="help-block small" ng-if="agentUi.userType === 'AGENT' && agentMembersLabel()" ng-bind="agentMembersLabel()"></div>
												<a href="" class="small" ng-if="agentUi.canEditGroups" ng-click="openAgentGroupManager()">
													<i class="fa fa-pencil"></i> Manage Groups
												</a>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-5 control-label">Is Customer </label>
										<div class="col-md-7">
											<div class="checkbox">
												<label class="i-checks"> <input type="checkbox"
													id="isCustomer" class="checkbox style-0" name="isCustomer"
													ng-model="soa.isCustomer"> <i></i>
												</label>
											</div>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-5 control-label"> Customer
										</label>
										<div class="col-md-7">
											<selectivity list="customerList" property="soa.customerCode" id="customerCode" object="customerCode"></selectivity>
										</div>
									</div>
								<div class="form-group">
										<label class="col-md-5 control-label"> Payer Group
										</label>
										<div class="col-md-7">
											<selectivity list="payerGroupList" property="soa.payergroupcode" id="payergroupcode" object="payergroupcode"></selectivity>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-5 control-label">POL</label>
										<div class="col-md-7">
											<selectivity list="voyagePolList" property="soa.pol"
												name="pol"></selectivity>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-5 control-label">Currency</label>
										<div class="col-md-7">
											<select class="form-control input-sm" ng-model="soa.currency" ng-change="onSoaCurrencyChange()">
												<option value="USD">USD</option>
												<option value="AED">AED</option>
											</select>
										</div>
									</div>

								</fieldset>
						
									</fieldset>
									</div>
						<!-- <div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
								<div class="form-group">
									<div class="col-md-3"></div>
									<div class="col-md-1">
										<div class="checkbox">
											<label class="i-checks"> <input type="checkbox"
												id="isActive" class="checkbox style-0" name="Active"
												ng-model="soa.isInvoiceAmount" /> <i></i>
											</label>
										</div>
									</div>
									<label class="col-md-4 control-label"> Invoice Amount </label>
									
								</div>
								</fieldset>
						</div> -->
				</div>
						<a id="SOACustomerExport" stype="display:none"
						href="filePath/SOACustomer.xls"
						download="SOACustomer.xls"></a>
						<a id="SOACustomerExport1" stype="display:none"
						href="filePath/Receivables.xls"
						download="Receivables.xls"></a>
						<a id="SOACustomerExportAdrian" stype="display:none"
						href="filePath/Receivable_SOA.xls"
						download="Receivable_SOA.xls"></a>
						<a id="SOACustomerExportTrade" stype="display:none"
						href="filePath/TradeDebitorAgeingReport.xls"
						download="TradeDebitorAgeingReport.xls"></a>
						<!-- Form Action -->
						
						<div style="font-size: 14px; padding: 0; color: red;">
				<br>
			<span> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Note :-1) Company Multiple Selection will work only for View Consolidated, Export Consolidated Excel & Export Customer AgeWise Excel buttons. For remaining buttons select only one company at a time.
			 </span><br> 
			 <span> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  2) Payer Group Drop down will work only for Send SOA button.
			 </span>
		</div>
				
						<div class="form-actions">
					         <div class="row">
						          <div class="col-md-12 ">
           							<button class="btn btn-success" ng-click="viewsoaCustomerReport(trialBalanceForm)" ng-disabled="soa.soacheck">
            								<i class="fa fa-search"></i>View Report
           							</button>
           							<button class="btn btn-success" ng-click="viewsoaConsolidated()" ng-disabled="soa.soaviewcheck">
            								<i class="fa fa-search"></i>View Consolidated
           							</button>
           							<button class="btn btn-primary" ng-click="exportsoaCustomerExcel(trialBalanceForm)" ng-disabled="soa.soaexpcheck">
            								Export Excel
           							</button>
           							<button class="btn btn-primary" ng-click="exportsoaConsolidatedExcel()" ng-disabled="soa.soaexccheck">
            								Export Consolidated Excel
           							</button>
           							<button class="btn btn-success" ng-click="exportsoaConsolidatedExcelFdr()" ng-show="!agentviewonly" ng-disabled="soa.soaexccheck">
            								Export Consolidated Excel with FDR
           							</button>
           							<button class="btn btn-primary" ng-click="ViewBulkMailDiv(trialBalanceForm)">
            								Bulk Print
           							</button>
           							<button class="btn btn-primary" ng-click="sendBulkMail()">
            								Bulk Mail
           							</button>
           							<button class="btn btn-primary" ng-click="sendSOA(trialBalanceForm)">
            								Send SOA
           							</button>
           							<button class="btn btn-primary" ng-click="viewsoaConsolidatedIws()" ng-show="!agentviewonly">
            								SOA with Ex-Voyage
           							</button>
           							<button class="btn btn-primary" ng-click="exportreceivable()"  ng-show="!agentviewonly">
            								Receivable
           							</button>
           							<button ng-if="soa.companyCode == 'C0001'" class="btn btn-primary" ng-click="exportsoaConsolidatedExcelAdrian() " ng-show="!agentviewonly">
            								Receivable SOA
           							</button>
           								<button ng-if="soa.companyCode == 'C0001'" class="btn btn-primary" ng-click="exportsoapayerGroup() " ng-show="!agentviewonly" ng-disabled="isSOAExporting">
            								Export Payer Group SOA
           							</button>
           							<button class="btn btn-primary" ng-click="exportCustomerAgeWiseExcel(trialBalanceForm)" ng-disabled="soa.soaexagecheck">
            								Export Customer AgeWise Excel
           							</button>
           							<button class="btn btn-primary" ng-click="exportCustomertrade1AgeWiseExcel()" ng-disabled="soa.soaextradecheck">
            								Export TradeDebtor Agewise Excel
           							</button>
						           <button class="btn btn-info" type="reset" class="btn btn-success" ng-click="formreset()">
						            <i class="fa fa-undo"></i>Reset
						           </button>
         						 </div>
        						 </div>
       					</div>
         				<br>
         				<div class="row" ng-if ="isBulkMail">
         					<div class="col-sm-12 col-md-4 col-lg-4" >
								<fieldset>
									<div class="form-group" >
										<label class="col-md-5 control-label"> Invoice Type
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="invoiceTypeList" property="objsoa.invoiceType" id="invoiceType" object="invoiceType"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>
							
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group" ng-if="isPayerselected">
										<label class="col-md-5 control-label"> Invoice
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											 <select id="txtInvoice" multiple="multiple" name="multiselect[]" ng-model="objsoa.bulkInvoice"
											 ng-options="option.text for option in invoiceList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in invoiceList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>
							
         					<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<button class="btn btn-success" ng-click="bulkPrint()">
            								Bulk Print
           								</button>
									</div>
								</fieldset>
							</div>
							
							
         				</div>
         				<div class="row">
         					<div class="col-xs-12">
         				 		<div id="jqgrid" ng-if =!isConsolidated>
									<table id="soaCustomerGrid"></table>
									<div id="soaCustomerPage"></div>
								</div>
							</div>
         				</div>	
         				
         				<div class="row">
         					<div class="col-xs-12">
         				 		<div id="jqgrid1" ng-if ="isConsolidated && !soa.isInvoiceAmount">
									<table id="soaConsolidatedGrid"></table>
									<div id="soaConsolidatedPage"></div>
								</div>
							</div>
         				</div>
         				
         				<div class="row">
         					<div class="col-xs-12">
         				 		<div id="jqgrid1" ng-if ="isConsolidated && soa.isInvoiceAmount" >
									<table id="soaConsolidatedGridinv"></table>
									<div id="soaConsolidatedPageinv"></div>
								</div>
							</div>
         				</div>
					     	

					</form>
				</div> <!-- /panel-body -->
			</div> <!-- /panel-default -->
		</div>
	</div>
</div>

<!-- ════════════════════════════════════════════════════════════════════
     Payer SOA Popup — same template used in receivableAgewise.jsp
     ════════════════════════════════════════════════════════════════════ -->
<script type="text/ng-template" id="payerBreakupModal">
    <div class="modal-header" style="background-color:#2c6496; color:#fff; padding:10px 15px;">
        <h4 class="modal-title" style="margin:0;">
            <i class="fa fa-list"></i> Payer Statement Of Account
            <button type="button" class="close" ng-click="closeBreakupModal()"
                    style="color:#fff; opacity:1; margin-top:-2px;">
                <span>&times;</span>
            </button>
        </h4>
    </div>

    <div class="modal-body" style="padding:15px; background-color:#f5f5f5;">
        <div style="background:#fff; border:1px solid #ddd; padding:10px 15px; margin-bottom:10px;">
            <div class="row">
                <div class="col-md-6"><strong>Payer Name : </strong> {{breakupPayerName}}</div>
                <div class="col-md-6 text-right"><strong>As On Date : </strong> {{breakupAsOnDate}}</div>
            </div>
        </div>

        <div style="background:#2c6496; color:#fff; padding:6px 10px; font-weight:bold; margin-bottom:0; display:flex; justify-content:space-between;">
            <span>PAYER DETAILS</span>
            <span>As On Date : {{breakupAsOnDate}}</span>
        </div>

        <div class="table-responsive" style="margin-bottom:0; max-height:420px; overflow-y:auto; overflow-x:auto;">
            <table class="table table-bordered table-condensed"
                   style="margin-bottom:0; font-size:11px; background:#fff; width:auto; min-width:100%; white-space:nowrap;">
                <thead style="position:sticky; top:0; z-index:10;">
                    <tr style="background:#2c6496; color:#fff; text-align:center;">
                        <th colspan="10" style="text-align:center; border-right:2px solid #fff;">INVOICE</th>
                        <th colspan="6" style="text-align:center;">VOUCHER NO</th>
                    </tr>
                    <tr style="background:#2c6496; color:#fff; font-size:10px; text-align:center;">
                        <th style="min-width:130px;">Voucher No</th>
                        <th style="min-width:80px;">Date</th>
                        <th style="min-width:55px;">Ageing<br/>(Days)</th>
                        <th style="min-width:100px;">Job No /<br/>Client Ref No</th>
                        <th style="min-width:70px;">Vessel</th>
                        <th style="min-width:70px;">Voyage</th>
                        <th style="min-width:45px;">POL</th>
                        <th style="min-width:45px;">POD</th>
                        <th style="min-width:80px;">Sailing Date</th>
                        <th style="min-width:75px; border-right:2px solid #fff;">Cr (USD)</th>
                        <th style="min-width:120px;">Voucher No</th>
                        <th style="min-width:80px;">Date</th>
                        <th style="min-width:100px;">Cheque No</th>
                        <th style="min-width:120px;">Description</th>
                        <th style="min-width:75px;">Dr (USD)</th>
                        <th style="min-width:85px;">Balance (USD)</th>
                    </tr>
                    <tr style="background:#3a3a3a; color:#fff; text-align:center;">
                        <td colspan="16" style="padding:4px;"><strong>Transaction Details</strong></td>
                    </tr>
                </thead>
                <tbody>
                    <tr ng-repeat="line in payerBreakupList"
                        ng-class="{'soa-group-even': (line.receiptVoucherNo || line.receiptAmt) && (line.groupIndex % 2 === 0),
                                   'soa-group-odd' : (line.receiptVoucherNo || line.receiptAmt) && (line.groupIndex % 2 !== 0),
                                   'soa-group-top' : (line.receiptVoucherNo || line.receiptAmt) && ($index === 0 || payerBreakupList[$index-1].groupIndex !== line.groupIndex)}">
                        <td style="font-size:10px;">{{line.invoiceNo}}</td>
                        <td style="font-size:10px; text-align:center;">{{line.invoiceDate}}</td>
                        <td style="font-size:10px; text-align:center;">
                            <span ng-if="line.ageingDays" style="font-weight:bold;"
                                  ng-style="{'color': line.ageingDays > 90 ? '#c0392b' : (line.ageingDays > 60 ? '#e67e22' : '#27ae60')}">
                                {{line.ageingDays}}
                            </span>
                        </td>
                        <td style="font-size:10px; text-align:center;">{{line.jobNo}}</td>
                        <td style="font-size:10px; text-align:center;">{{line.vessel}}</td>
                        <td style="font-size:10px; text-align:center;">{{line.voyage}}</td>
                        <td style="font-size:10px; text-align:center;">{{line.pol}}</td>
                        <td style="font-size:10px; text-align:center;">{{line.pod}}</td>
                        <td style="font-size:10px; text-align:center;">{{line.sailingDate}}</td>
                        <td class="text-right" style="font-size:10px; border-right:2px solid #ddd;">
                            {{line.invoiceAmt | number:2}}
                        </td>
                        <td style="font-size:10px;">{{line.receiptVoucherNo}}</td>
                        <td style="font-size:10px; text-align:center;">{{line.receiptDate}}</td>
                        <td style="font-size:10px; text-align:center;">{{line.chequeNo}}</td>
                        <td style="font-size:10px;">{{line.description}}</td>
                        <td class="text-right" style="font-size:10px;">
                            <span ng-if="line.receiptAmt">{{line.receiptAmt | number:2}}</span>
                        </td>
                        <td class="text-right" style="font-size:10px;">
                            <span ng-if="line.balance">{{line.balance | number:2}}</span>
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>

        <div ng-if="payerAgeingList && payerAgeingList.length > 0" style="margin-top:4px;">
            <table class="table table-bordered table-condensed"
                   style="margin-bottom:0; font-size:12px; background:#fff; width:100%;">
                <thead>
                    <tr style="background:#2c6496; color:#fff; text-align:center; font-size:11px;">
                        <th style="text-align:center;">0-7</th>
                        <th style="text-align:center;">8-15</th>
                        <th style="text-align:center;">16-30</th>
                        <th style="text-align:center;">31-60</th>
                        <th style="text-align:center;">61-90</th>
                        <th style="text-align:center;">91-120</th>
                        <th style="text-align:center;">121-150</th>
                        <th style="text-align:center;">151 &amp; Above</th>
                        <th style="text-align:center;">Un Adjusted</th>
                        <th style="text-align:center;">Total Amt</th>
                    </tr>
                </thead>
                <tbody>
                    <tr ng-repeat="b in payerAgeingList" class="text-right" style="font-size:12px;">
                        <td>{{b.days0to15  | number:2}}</td>
                        <td>{{b.days16to30 | number:2}}</td>
                        <td>{{b.days31to45 | number:2}}</td>
                        <td>{{b.days46to60 | number:2}}</td>
                        <td>{{b.above60    | number:2}}</td>
                        <td>{{b.above90    | number:2}}</td>
                        <td>{{b.above100   | number:2}}</td>
                        <td>{{b.above120   | number:2}}</td>
                        <td class="text-right" style="color:#c0392b;">{{b.unAdjusted | number:2}}</td>
                        <td>{{b.totalAmount | number:2}}</td>
                    </tr>
                </tbody>
                <tfoot>
                    <tr style="background:#f0f0f0; font-weight:bold; font-size:12px;">
                        <td colspan="9" class="text-right" style="padding-right:10px;">
                            Ledger Balance As on {{breakupAsOnDate}}
                        </td>
                        <td class="text-right">{{payerAgeingList[0].totalAmount | number:2}}</td>
                    </tr>
                </tfoot>
            </table>
        </div>
    </div>

    <div class="modal-footer" style="padding:8px 15px; display:flex; align-items:center; justify-content:space-between;">
        <div></div>
        <div style="text-align:center;">
            <button class="btn btn-sm btn-success" ng-click="exportPayerSoaBreakup()" style="margin-right:8px;">
                <i class="fa fa-file-excel-o"></i> Export Excel
            </button>
            <button class="btn btn-sm btn-default" ng-click="closeBreakupModal()">
                <i class="fa fa-times"></i> Close
            </button>
        </div>
        <div></div>
    </div>
</script>

<!-- Agent Group manager : create / delete a group, add / remove a member (principal finance users only) -->
<script type="text/ng-template" id="soaAgentGroupModal">
    <div class="modal-header">
        <button type="button" class="close" ng-click="closeAgentGroupManager()"><span>&times;</span></button>
        <h4 class="modal-title"><i class="fa fa-users"></i> Manage Agent Groups</h4>
    </div>
    <div class="modal-body">
        <div class="row">
            <div class="col-sm-5">
                <label>Groups</label>
                <select size="9" class="form-control" ng-model="agentMgr.group"
                        ng-options="g.id as g.text for g in agentUi.groups"></select>
                <div class="input-group" style="margin-top:8px;">
                    <input type="text" class="form-control input-sm" ng-model="agentMgr.newName" placeholder="New group name" maxlength="100">
                    <span class="input-group-btn">
                        <button type="button" class="btn btn-sm btn-success" ng-click="agentMgrAddGroup()"><i class="fa fa-plus"></i> Add</button>
                    </span>
                </div>
                <button type="button" class="btn btn-sm btn-danger" style="margin-top:8px;" ng-disabled="!agentMgr.group" ng-click="agentMgrDeleteGroup()">
                    <i class="fa fa-trash-o"></i> Delete Group
                </button>
            </div>
            <div class="col-sm-7">
                <label>Agents in {{agentMgrSelected() ? agentMgrSelected().text : '-'}}</label>
                <ul class="list-group" style="max-height:230px; overflow-y:auto;">
                    <li class="list-group-item" ng-repeat="m in agentMgrMembers()">
                        {{m.id}} - {{m.text}}
                        <a href="" class="pull-right text-danger" ng-click="agentMgrRemoveMember(m)"><i class="fa fa-times"></i> Remove</a>
                    </li>
                    <li class="list-group-item text-muted" ng-if="agentMgr.group && agentMgrMembers().length === 0">No agents in this group</li>
                </ul>
                <div class="input-group" ng-if="agentMgr.group">
                    <select class="form-control input-sm" ng-model="agentMgr.addEmp"
                            ng-options="a.id as (a.id + ' - ' + a.text) for a in agentMgrCandidates()">
                        <option value="">Select an agent to add</option>
                    </select>
                    <span class="input-group-btn">
                        <button type="button" class="btn btn-sm btn-success" ng-disabled="!agentMgr.addEmp" ng-click="agentMgrAddMember()"><i class="fa fa-plus"></i> Add</button>
                    </span>
                </div>
            </div>
        </div>
    </div>
    <div class="modal-footer">
        <button type="button" class="btn btn-sm btn-default" ng-click="closeAgentGroupManager()"><i class="fa fa-times"></i> Close</button>
    </div>
</script>

<a id="PayerSOAExport" style="display:none;" href="" download="PayerSOA.xls"></a>

<style type="text/css">
    .modal-xl .modal-dialog { width: 98%; max-width: 1600px; margin: 10px auto; }
    .modal-xl .modal-body { max-height: 80vh; overflow-y: auto; }
    .modal-xl .table-responsive thead th { position: sticky; top: 0; z-index: 5; }
    .soa-group-even, .soa-group-odd { background-color: #ddeeff !important; }
    .soa-group-top td { border-top: 2px solid #aac8e8 !important; }
</style>