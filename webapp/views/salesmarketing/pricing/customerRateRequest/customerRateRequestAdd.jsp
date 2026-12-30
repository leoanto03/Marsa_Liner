<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="quotationForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">

									<div class="input-group">
										<selectivity list="mloList" property="quotation.mloCode"
											id="mlo_id" ng-model="quotation.mloCode" name="mlo_id"
											validation="required" friendly-name="CUSTOMER"
											form-name="quotationForm" disabled="disabled"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('MLO')" style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>

								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">Date of Issue</label>
								<div class="col-md-7 ">
									<input type="text" class="form-control input-sm"
										name="dataOfIssues" id="dataOfIssues"
										ng-model="quotation.dataOfIssues" disabled
										friendly-name="Date of Issue" disabled="disabled" />
								</div>
							</div>
							<div class="form-group"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="vesselList" property="quotation.vessel"
										id="vessel_id" ng-model="quotation.vessel" name="vessel_id"
										friendly-name="VESSEL" form-name="quotationForm"
										disabled="disabled"></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('VESSEL')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
							<div class="form-group"
								ng-show="quotation.quotationType == 'TENDER'">
								<label class="col-md-5 control-label">Tender Share</label>
								<div class="col-md-7">								   
									<input type="text"
									ng-model="quotation.tendershare" id="tendershare" ng-disabled="disabled"
									class="form-control input-sm text-right"> 
									 
									</div>
								</div>
								 <div class="form-group"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">TEUS</label>
								<div class="col-md-7">								   
									<!-- <input type="text"
									ng-model="quotation.teus" id="teus"  
									class="form-control input-sm text-right" >  -->
									 <input type="text" text-align="right" placeholder="0.00"
									class="text-right form-control input-sm pull-right"
									name="teus" ng-model="quotation.teus"
									id="teus" friendly-name="Teus"
									ng-pattern-restrict="^\d+(?:\.\d{0,2})?$">
									</div>
								</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Currency</label>
								<div class="col-md-7">
									<div class="input-group">
										<selectivity list="currencyList"
											property="quotation.currencyCode" id="currency_id"
											ng-model="quotation.currencyCode" name="currencyCode"
											validation="required" friendly-name="Currency"
											form-name="quotationForm" disabled="disabled"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('CURRENCY')" style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label">Quotation
									Type</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="quotationTypeList"
										property="quotation.quotationType" id="quotationType_id"
										name="quotationType_id" ng-model="quotation.quotationType"
										object="quotationType" friendly-name="Quotation Type"
										validation="required" form-name="quotationForm"
										disabled="disabled"></selectivity>

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('QUOTTYPE')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
							<div class="form-group"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="voyageList" property="quotation.voyage"
										id="voyage_id" ng-model="quotation.voyage" name="voyage_id"
										friendly-name="VOYAGE" form-name="quotationForm"
										disabled="disabled"></selectivity>

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('VOYAGE')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>

							</div>
							 <div class="form-group"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Projected Volume</label>
								<div class="col-md-7">								   
									<input type="text"
									ng-model="quotation.projVolume" id="projVolume"  
									class="form-control input-sm text-right" > 
									 
									</div>
								</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Freight Status</label>
								<div class="col-md-7 ">
									<label class="control-label">SOC</label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Exchange Rate</label>
								<div class="col-md-7">
									<label class="control-label">1</label>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<div class="form-group">
							<label class="col-md-6 control-label">Payment Terms</label>
							<div class="col-md-7">
								<label class="control-label">{{quotation.paymentTerms}}</label>
							</div>
						</div>
				
					</div>
				
				</div>
				<div class="" ng-repeat="(tIndex, table) in quotation.charges">
					<table class="table table-striped b-t b-light">
						<tr>
							<th colspan=1 class="width_1 text-center"></th>
							<th colspan=1 class="width_10 text-center">Terms Of Shipment</th>
							<th colspan=1 class="width_10 text-center">SERVICE</th>
							<th colspan=1 class="width_9 text-center">POL</th>
							<th colspan=1 class=" width_9 text-center">POD</th>
							<th colspan=1 class=" width_10 text-center">PAYER</th>							
							<th colspan=1 class="width_13 text-center">VALID FROM</th>
							<th colspan=1 class="width_13 text-center">VALID TILL</th>
							<th colspan=1 class="width_1 text-center">T/S</th>	
							<th colspan=1 class="width_1"></th>
							<th colspan=1 class="width_1"></th>
						</tr>
						<tbody ng-repeat="(trIndex, row) in table.chargesDetails"
							ng-controller="customerratereqtableCtrl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"
										ng-disabled="row.disabled"> <i></i>
								</label></td>
								<td class=" width_10">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="termsofshipmentList"
												property="row.termsofshipment"
												id="termsofshipment{{trIndex}}"
												ng-model="row.termsofshipment" validation="required"
												name="termsofshipment{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(Terms Of Shipment )'}}"
												form-name="quotationForm" disabled="row.disabled"></selectivity>
										</div>
									</div>
								</td>
								<td class=" width_10" ng-if="companydetails.text =='C0003'"><selectivity list="sectorList"
										property="row.service" id="service{{trIndex}}" validation="required"
										ng-model="row.service"  
										name="service{{trIndex}}"  
										friendly-name="{{ 'Row' + ($index+1) + '(Service)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity></td>
										<td class=" width_10" ng-if="companydetails.text !='C0003'"><selectivity list="sectorList"
										property="row.service" id="service{{trIndex}}" 
										ng-model="row.service"  
										name="service{{trIndex}}"  
										friendly-name="{{ 'Row' + ($index+1) + '(Service)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity></td>
								<td class=" width_9"><selectivity list="row.portList"
										property="row.pol" id="pol{{trIndex}}" ng-model="row.pol"
										validation="required" name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pol)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity></td>
								<td class=" width_9"><selectivity list="row.portList"
										property="row.pod" id="pod{{trIndex}}" ng-model="row.pod"
										validation="required" name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pod)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity></td>
								<td class=" width_10">
									  <selectivity list="quotation.payerList"
										property="row.payer" id="payer{{trIndex}}"
										ng-model="row.payer" validation="required"
										name="payer{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Payer)'}}"
										form-name="quotationForm" ></selectivity>
								</td>
								<!-- <td class=" width_9"><input type="text"
									ng-model="row.payment" id="payment{{trIndex}}" disabled
									class="form-control input-sm"></td> -->
								<td class=" width_10">
									<div class="input-group input-append date"
										id="subValidfromDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											name="subValidfrom" id="subValidfrom{{trIndex}}"
											ng-model="row.subValidfroms" placeholder='dd/mm/yyyy'
											ng-disabled="row.disabled" 	validation="date_picker"  /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</td>
								<td class=" width_10">
									<div class="input-group input-append date"
										id="subValidToDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											name="subValidTo" id="subValidTo{{trIndex}}"
											ng-model="row.subValidTos" placeholder='dd/mm/yyyy' 	validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</td>
							 	<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.trans" id="isTrans{{trIndex}}"
										> <i></i>
								</label></td>
								<td class=" width_1" rowspan=2>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td>
								<td class=" width_1" rowspan=2>
									<button ng-click="copyQuot(trIndex,row)" ng-if="trIndex!=0"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Copy" ng-disabled="row.disabled">
										<i class="fa fa-copyright"></i>
									</button>
								</td>
							</tr>
							<tr>
								<td></td>
								<td><b>REMARKS</b></td>
								<td colspan="2"><textarea ng-model="row.remarks"
										id="remarks" rows="2" class="form-control"></textarea></td>
										
													<td ><b ng-if="companydetails.text=='C0001'">PRICING REFERENCE</b></td>
								<td colspan="2"> <span ng-if="companydetails.text=='C0001'"></span><textarea ng-model="row.pricingremarks"
										id="pricingremarks" rows="2" class="form-control"></textarea></span></td>
										 
										
										  <td><b>PHC PAYER</b></td>
        <td colspan="1"> 
          <selectivity list="payerList"
          property="row.phcpayer" id="phcpayer{{trIndex}}"
          ng-model="row.phcpayer"  
          name="phcpayer{{trIndex}}"
          friendly-name="{{ 'Row' + ($index+1) + '(PHC Payer)'}}"
          form-name="quotationForm" disabled="row.disabled"></selectivity>
          </td>
							</tr>
<tr>
	<td colspan="2"><b>LUMP SUM</b></td>
		<td colspan="1">QTY-1<input type="text" ng-model="row.qty1"
										id="qty1"  class="form-control text-right"></td>
		<td colspan="1">RATE-1<input type="text" ng-model="row.rate1"
										id="rate1"  class="form-control text-right"></td>
		<td colspan="1">QTY-2<input type="text" ng-model="row.qty2"
										id="qty2"  class="form-control text-right"></td>
		<td colspan="1">RATE-2<input type="text" ng-model="row.rate2"
										id="rate2"  class="form-control text-right"></td>										
	    <td colspan="1">QTY-3<input type="text" ng-model="row.qty3"
										id="qty3"  class="form-control text-right"></td>
		<td colspan="1">RATE-3<input type="text" ng-model="row.rate3"
										id="rate3"  class="form-control text-right"></td> 
	</tr>
							<tr>
								<td colspan="5">
									<div id="handsondiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</td>
								<td colspan="5">
									<div id="handsonprevdiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handsonPrev{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</td>
							</tr>
						</tbody>
					</table>
					
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
									
									  <button class="btn btn-success" type="button"  ng-click="submit(quotationForm,quotation)">
           <i class="fa fa-save"></i>
           Generate Quotation
          </button>
           
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Back
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
	<div class="row">
		<div class="col-sm-12 col-md-12 col-lg-12">
			<span class="padding-left-10"> <a
				class="btn btn-primary btn-sm" data-ng-click="algorithmView()">
					Algorithm </a>
			</span>
		</div>
	</div>
</div>
<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> Quotation Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='Quotation Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/Quotation_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>
