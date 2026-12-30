<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
	       <form class="form-horizontal" name="profitLossSearchForm">
		        <div class="row">
		    	   <div class="col-sm-12 col-md-12 col-lg-12">
		    	   		
		    	   		<div class="col-sm-3">
							<fieldset>
								<div class="form-group">
										<label class="col-md-5 control-label"> Company
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="companyList" property="arAgewise.companyCode" id="companyCode" object="companyCode"></selectivity>
										</div>
									</div>
							</fieldset>
						</div>
						
						
			         	<div class="col-sm-3">
							<fieldset>
								<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">Date
										<span style="color: red;">*</span></label>
										<div class="col-md-7">
												<div class="input-group input-append date" id="ar_fromDate">
			   									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
			   									ng-model="arAgewise.fromDate" name="fromDate" id="fromDate">
												 <span class="input-group-addon add-on">
			           								<span class="glyphicon glyphicon-calendar"></span>
			       								 </span>
							     				</div>
										</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-3">
						 <div class="form-group">
				        <label class="col-md-4 control-label">Payment Center

				         </label>
				        <div class="col-md-5">
				            <selectivity list="paymentCenterList" ng-model="arAgewise.paymentCenter"
				             property="arAgewise.paymentCenter" id="paymentCenter"  object="paymentCenter"  name="paymentCenter"
				            validation = "required" friendly-name="Payment Center" ></selectivity>
				        </div>
				       </div>
						</div>
						<div class="col-sm-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Currency</label>
									<div class="col-md-7">
										<select class="form-control input-sm" id="arCurrency" ng-model="arAgewise.currency" ng-change="onCurrencyChange()">
											<option value="USD">USD</option>
											<option value="AED">AED</option>
										</select>
									</div>
								</div>
							</fieldset>
						</div>
							<!-- Agent logins (employee_master.sa_right='Y') get the single option Agent, locked. Everyone else gets Agent / Principal / Both. -->
							<div class="col-sm-3">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label">User Type</label>
										<div class="col-md-7">
											<select class="form-control input-sm" ng-model="agentUi.userType"
												ng-disabled="!agentUi.canSwitch" ng-change="onUserTypeChange()"
												ng-options="o.id as o.text for o in agentUi.options">
											</select>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-3">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label">Agent Group</label>
										<div class="col-md-7">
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
								</fieldset>
							</div>
					</div>
	        	</div>
	        	
	        		<div class="form-actions">
					         <security:authorize access="hasRole('${form_code}_${view}')">
							<button class="btn btn-success" ng-click="viewARReceivableAgewise()">
				            	<i class="fa fa-search"></i>View Format 1
				            </button>
				            <button class="btn btn-success" ng-click="viewARReceivableAgewiseSecondary()">
				            	<i class="fa fa-search"></i>View Format 2
				            </button>
				            <button class="btn btn-success" ng-click="viewARReceivableAgewiseFormat3()">
				            	<i class="fa fa-search"></i>View Agewise by Acct Manager
				            </button>
				            </security:authorize>
				           <%--  <security:authorize access="hasRole('${form_code}_${export}')"> --%>
				            <button class="btn btn-primary" ng-click="exportARReceivableAgewise()">
		            			<i class="fa fa-search"></i>Export Format 1
		       				</button>
		       				
		       				<button class="btn btn-primary" ng-click="exportARReceivableAgewiseSecondary()">
		            			<i class="fa fa-search"></i>Export Format 2
		       				</button>
		       				
		       				<button class="btn btn-primary" ng-click="exportARReceivableAgewiseFormat3()">
		            			<i class="fa fa-search"></i>Export Agewise by Acct Manager
		       				</button>
		       				<%-- </security:authorize> --%>
				            <button class="btn btn-info" ng-click="reset()">
				           		 <i class="fa fa-undo"></i>Reset
				            </button>
				            <button class="btn btn-success"   ng-click="receivableEntry()">
				            	<i class="fa "></i>SOA Projection
				            </button>
  					</div>
	        	<a id="ARReceivableExport" stype="display:none"
						href="filePath/AccountReceivable.xls"
						download="AccountReceivable.xls"></a>
		       <div class="row" ng-if = "isPrimary">
		       		<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10" id="jqgrid">
						<table id="arAgewiseReportGrid"></table>
						<div id="arAgewiseReportGridPage"></div>
					</div>	
		       </div>
		       
		       <div class="row" ng-if = "isSecondary">
		       		<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10" id="jqgrid1">
						<table id="arAgewiseReportSecondaryGrid"></table>
						<div id="arAgewiseReportSecondaryGridPage"></div>
					</div>	
		       </div>
		       
		       <div class="row" ng-if = "isFormat3">
		       		<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10" id="jqgrid1">
						<table id="arAgewiseReportFormat3Grid"></table>
						<div id="arAgewiseReportFormat3GridPage"></div>
					</div>	
		       </div>
	    	</form>
	    </div> <!-- /panel-body -->
	</div> <!-- /panel-default -->
   </div> <!-- /wrapper-md -->

<!-- Payer Breakup Modal -->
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

        <!-- Payer Info Header -->
        <div style="background:#fff; border:1px solid #ddd; padding:10px 15px; margin-bottom:10px;">
            <div class="row">
                <div class="col-md-6">
                    <strong>Payer Name : </strong> {{breakupPayerName}}
                </div>
                <div class="col-md-6 text-right">
                    <strong>As On Date : </strong> {{breakupAsOnDate}}
                </div>
            </div>
        </div>

        <!-- Section Title -->
        <div style="background:#2c6496; color:#fff; padding:6px 10px; font-weight:bold; margin-bottom:0; display:flex; justify-content:space-between;">
            <span>PAYER DETAILS</span>
            <span>As On Date : {{breakupAsOnDate}}</span>
        </div>

        <!-- Transaction Details Table -->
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
                        <!-- INVOICE side (left) -->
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
                        <!-- RECEIPT side (right) -->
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

        <!-- Ageing Summary Table -->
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
                        <td>{{b.days0to15    | number:2}}</td>  <!-- 0-7   -->
                        <td>{{b.days16to30   | number:2}}</td>  <!-- 8-15  -->
                        <td>{{b.days31to45   | number:2}}</td>  <!-- 16-30 -->
                        <td>{{b.days46to60   | number:2}}</td>  <!-- 31-60 -->
                        <td>{{b.above60      | number:2}}</td>  <!-- 61-90 -->
                        <td>{{b.above90      | number:2}}</td>  <!-- 91-120 -->
                        <td>{{b.above100     | number:2}}</td>  <!-- 121-150 -->
                        <td>{{b.above120     | number:2}}</td>  <!-- 151+  -->
                        <td class="text-right" style="color:#c0392b;">
                            {{b.unAdjusted | number:2}}
                        </td>
                        <td>{{b.totalAmount  | number:2}}</td>
                    </tr>
                </tbody>
                <tfoot>
                    <tr style="background:#f0f0f0; font-weight:bold; font-size:12px;">
                        <td colspan="9" class="text-right" style="padding-right:10px;">
                            Ledger Balance As on {{breakupAsOnDate}}
                        </td>
                        <td class="text-right">
                            {{payerAgeingList[0].totalAmount | number:2}}
                        </td>
                    </tr>
                </tfoot>
            </table>
        </div>

    </div>

    <!-- Modal Footer -->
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

<!-- Hidden download link for Payer SOA Excel -->
<a id="PayerSOAExport" style="display:none;" href="" download="PayerSOA.xls"></a>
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


<style type="text/css">
    .modal-xl .modal-dialog {
        width: 98%;
        max-width: 1600px;
        margin: 10px auto;
    }
    .modal-xl .modal-body {
        max-height: 80vh;
        overflow-y: auto;
    }
    .modal-xl .table-responsive thead th {
        position: sticky;
        top: 0;
        z-index: 5;
    }

    /* SOA modal — all receipted rows get the same blue highlight */
    .soa-group-even,
    .soa-group-odd  { background-color: #ddeeff !important; }

    /* Thicker top border where a new group starts */
    .soa-group-top td { border-top: 2px solid #aac8e8 !important; }
</style>

