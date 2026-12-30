<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
	       <form class="form-horizontal" name="payableAgeWiseSearchForm">
		        <div class="row">
		    	   <div class="col-sm-12 col-md-12 col-lg-12">
		    	   		<div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"> Company
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<!-- <selectivity list="companyList" property="apAgewise.companyCode" id="companyCode" object="companyCode"></selectivity> -->
										
										 <select id="txtCompanyCode" multiple="multiple" name="multiselect[]" ng-model="apAgewise.objCompanyCodes"
										 ng-options="option.id as option.text for option in companyList" data-dropdownmultiselect>    
										   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
										   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
										</select>
									</div>
								</div>
							</fieldset>
						</div>
			         	<div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">From Date
										</label>
										<div class="col-md-7">
												<div class="input-group input-append date" id="ap_fromDate">
			   									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
			   									ng-model="apAgewise.fromDate" name="fromDate" id="fromDate">
												 <span class="input-group-addon add-on">
			           								<span class="glyphicon glyphicon-calendar"></span>
			       								 </span>
							     				</div>
										</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">To Date
										<span style="color: red;">*</span></label>
										<div class="col-md-7">
												<div class="input-group input-append date" id="ap_toDate">
			   									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
			   									ng-model="apAgewise.toDate" name="toDate" id="toDate">
												 <span class="input-group-addon add-on">
			           								<span class="glyphicon glyphicon-calendar"></span>
			       								 </span>
							     				</div>
										</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5">Currency
									<span style="color: red;">*</span></label>
									<div class="col-md-7">
										<select class="form-control input-sm" id="currency" ng-model="apAgewise.currency" ng-change="onCurrencyChange()">
											<option value="USD">USD</option>
											<option value="AED">AED</option>
										</select>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
	        	</div>
	        	<div class="row">
	        		<div class="col-sm-12 col-md-12 col-lg-12">
	        			<div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5">Zero Balance</label>
									<div class="col-md-7">
										<div class="ap-zero-toggle">
											<span class="ap-zero-toggle-text">Without Zero</span>
											<label class="ap-zero-switch">
												<input type="checkbox" ng-model="apAgewise.withZero">
												<span class="ap-zero-slider"></span>
											</label>
											<span class="ap-zero-toggle-text">With Zero</span>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
	        	</div>
	        	<a id="APPayableExport" stype="display:none"
						href="filePath/AccountPayable.xls"
						download="AccountPayable.xls"></a>
							<a id="APPayableExportnew" stype="display:none"
						href="filePath/Unallocatedinv_AccountPayable.xlsx"
						download="Unallocatedinv_AccountPayable.xlsx"></a>
		       <div class="form-actions">
		         <div class="row">
			          <div class="col-md-12 ">
			          	<security:authorize access="hasRole('${form_code}_${view}')">
							<button class="btn btn-success" ng-click="viewAPPayableAgewise();" ng-disabled="apAgewise.paycheck">
				            	<i class="fa fa-search"></i>View Report
				            </button>
				            </security:authorize>
				            <%--  <security:authorize access="hasRole('${form_code}_${export}')"> --%>
				            <button class="btn btn-primary" ng-click="exportAPPayableAgewise();" ng-disabled="apAgewise.payexcheck">
		            			<i class="fa fa-search"></i>Export Excel
		       				</button>
		       				  <button class="btn btn-primary" ng-click="exportAPPayableAgewisenew();" ng-disabled="apAgewise.payexnewcheck">
		            			<i class="fa fa-search"></i>Unallocated invoice Export Excel
		       				</button>
		       				<%-- </security:authorize> --%>
				            <button class="btn btn-info" ng-click="reset();">
				           		 <i class="fa fa-undo"></i>Reset
				            </button>
			          </div>
			     </div>
				</div>
		       <div class="row">
		       		<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10" id="jqgrid">
						<table id="apAgewiseReportGrid"></table>
						<div id="apAgewiseReportGridPage"></div>
					</div>	
		       </div>
	    	</form>
	    </div> <!-- /panel-body -->
	</div> <!-- /panel-default -->
   </div> <!-- /wrapper-md -->

<!-- Supplier Breakup Modal -->
<script type="text/ng-template" id="supplierBreakupModal">
    <div class="modal-header" style="background-color:#2c6496; color:#fff; padding:10px 15px;">
        <h4 class="modal-title" style="margin:0;">
            <i class="fa fa-list"></i> Supplier Statement Of Account
            <button type="button" class="close" ng-click="closeSupplierBreakupModal()"
                    style="color:#fff; opacity:1; margin-top:-2px;">
                <span>&times;</span>
            </button>
        </h4>
    </div>

    <div class="modal-body" style="padding:15px; background-color:#f5f5f5;">

        <div style="background:#fff; border:1px solid #ddd; padding:10px 15px; margin-bottom:10px;">
            <div class="row">
                <div class="col-md-6">
                    <strong>Supplier Name : </strong> {{breakupSupplierName}}
                </div>
                <div class="col-md-6 text-right">
                    <strong>As On Date : </strong> {{breakupAsOnDate}}
                </div>
            </div>
        </div>

        <div style="background:#2c6496; color:#fff; padding:6px 10px; font-weight:bold; margin-bottom:0; display:flex; justify-content:space-between;">
            <span>SUPPLIER DETAILS</span>
            <span>As On Date : {{breakupAsOnDate}}</span>
        </div>

        <div class="table-responsive" style="margin-bottom:0; max-height:420px; overflow-y:auto; overflow-x:auto;">
            <table class="table table-bordered table-condensed"
                   style="margin-bottom:0; font-size:11px; background:#fff; width:auto; min-width:100%; white-space:nowrap;">
                <thead style="position:sticky; top:0; z-index:10;">
                    <tr style="background:#2c6496; color:#fff; text-align:center;">
                        <th colspan="8" style="text-align:center; border-right:2px solid #fff;">INVOICE</th>
                        <th colspan="5" style="text-align:center;">PAYMENT VOUCHER</th>
                    </tr>
                    <tr style="background:#2c6496; color:#fff; font-size:10px; text-align:center;">
                        <th style="min-width:120px;">Invoice No</th>
                        <th style="min-width:80px;">Inv Date</th>
                        <th style="min-width:55px;">Ageing<br/>(Days)</th>
                        <th style="min-width:120px;">Party Inv No</th>
                        <th style="min-width:80px;">Party Inv Date</th>
                        <th style="min-width:60px;">Currency</th>
                        <th style="min-width:80px;">Cr Amt</th>
                        <th style="min-width:80px; border-right:2px solid #fff;">Paid Amt</th>
                        <th style="min-width:120px;">Pay Voucher No</th>
                        <th style="min-width:80px;">Pay Date</th>
                        <th style="min-width:100px;">Cheque No</th>
                        <th style="min-width:140px;">Description</th>
                        <th style="min-width:85px;">Balance</th>
                    </tr>
                    <tr style="background:#3a3a3a; color:#fff; text-align:center;">
                        <td colspan="13" style="padding:4px;"><strong>Transaction Details</strong></td>
                    </tr>
                </thead>
                <tbody>
                    <tr ng-repeat="line in supplierBreakupList"
                        ng-class="{'soa-paid-row': line.payVoucherNo}">
                        <td style="font-size:10px;">{{line.invoiceNo}}</td>
                        <td style="font-size:10px; text-align:center;">{{line.invoiceDate}}</td>
                        <td style="font-size:10px; text-align:center;">
                            <span ng-if="line.ageingDays" style="font-weight:bold;"
                                  ng-style="{'color': line.ageingDays > 90 ? '#c0392b' : (line.ageingDays > 60 ? '#e67e22' : '#27ae60')}">
                                {{line.ageingDays}}
                            </span>
                        </td>
                        <td style="font-size:10px;">{{line.partyInvoiceNo}}</td>
                        <td style="font-size:10px; text-align:center;">{{line.partyInvoiceDate}}</td>
                        <td style="font-size:10px; text-align:center;">{{line.currency}}</td>
                        <td class="text-right" style="font-size:10px;">{{line.amount | number:2}}</td>
                        <td class="text-right" style="font-size:10px; border-right:2px solid #ddd;">{{line.paidAmount | number:2}}</td>
                        <td style="font-size:10px;">{{line.payVoucherNo}}</td>
                        <td style="font-size:10px; text-align:center;">{{line.payDate}}</td>
                        <td style="font-size:10px; text-align:center;">{{line.chequeNo}}</td>
                        <td style="font-size:10px;">{{line.description}}</td>
                        <td class="text-right" style="font-size:10px;">{{line.balanceField | number:2}}</td>
                    </tr>
                </tbody>
            </table>
        </div>

        <!-- Ageing Summary -->
        <div ng-if="supplierAgeingList && supplierAgeingList.length > 0" style="margin-top:4px;">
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
                    <tr ng-repeat="b in supplierAgeingList" class="text-right" style="font-size:12px;">
                        <td>{{b.days0to15    | number:2}}</td>
                        <td>{{b.days16to30   | number:2}}</td>
                        <td>{{b.days31to45   | number:2}}</td>
                        <td>{{b.days46to60   | number:2}}</td>
                        <td>{{b.above60      | number:2}}</td>
                        <td>{{b.above90      | number:2}}</td>
                        <td>{{b.above100     | number:2}}</td>
                        <td>{{b.above120     | number:2}}</td>
                        <td class="text-right" style="color:#c0392b;">{{b.unAdjusted | number:2}}</td>
                        <td>{{b.totalAmount  | number:2}}</td>
                    </tr>
                </tbody>
                <tfoot>
                    <tr style="background:#f0f0f0; font-weight:bold; font-size:12px;">
                        <td colspan="9" class="text-right" style="padding-right:10px;">
                            Ledger Balance As on {{breakupAsOnDate}}
                        </td>
                        <td class="text-right">
                            {{supplierAgeingList[0].totalAmount | number:2}}
                        </td>
                    </tr>
                </tfoot>
            </table>
        </div>
    </div>

    <div class="modal-footer" style="padding:8px 15px; display:flex; align-items:center; justify-content:space-between;">
        <div></div>
        <div style="text-align:center;">
            <button class="btn btn-sm btn-success" ng-click="exportSupplierSoaBreakup()" style="margin-right:8px;">
                <i class="fa fa-file-excel-o"></i> Export Excel
            </button>
            <button class="btn btn-sm btn-default" ng-click="closeSupplierBreakupModal()">
                <i class="fa fa-times"></i> Close
            </button>
        </div>
        <div></div>
    </div>
</script>

<a id="SupplierSOAExport" style="display:none;" href="" download="SupplierSOA.xls"></a>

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
    .soa-paid-row td { background-color: #d4edda !important; }

    /* With Zero / Without Zero slide toggle (checked = With Zero) */
    .ap-zero-toggle { display: flex; align-items: center; gap: 6px; padding-top: 5px; white-space: nowrap; }
    .ap-zero-toggle-text { font-size: 12px; }
    .ap-zero-switch { position: relative; display: inline-block; width: 44px; height: 22px; margin: 0; }
    .ap-zero-switch input { opacity: 0; width: 0; height: 0; }
    .ap-zero-slider {
        position: absolute; cursor: pointer; inset: 0;
        background-color: #ccc; transition: .3s; border-radius: 22px;
    }
    .ap-zero-slider:before {
        position: absolute; content: ""; height: 18px; width: 18px; left: 2px; bottom: 2px;
        background-color: white; transition: .3s; border-radius: 50%;
    }
    .ap-zero-switch input:checked + .ap-zero-slider { background-color: #337ab7; }
    .ap-zero-switch input:checked + .ap-zero-slider:before { transform: translateX(22px); }
</style>

