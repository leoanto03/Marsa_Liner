<style>
/* .selectivity-single-select-input {
	width: 110px !important;
}
 */
.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
.ngdialog.ngdialog-theme-default {
    padding-bottom: 160px;
    padding-top: 345px;
}
.table>tbody>tr>td:last-child {
    border-right: 0px;
    position: sticky;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="transQuotForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Customer<span
									style="color: red;">*</span></label>
								<div class="col-md-7">
									<div class="input-group">

										<selectivity list="mloList" property="transQuot.mlo"
											id="mlo_id" ng-model="transQuot.mlo" name="mlo_id"
											nextvalue="payerName_id" validation="required"
											friendly-name="CUSTOMER" form-name="transQuotForm"
											disabled="disabled"></selectivity>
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

									<div class="input-group input-append date"
										id="dataOfIssuesDate">
										<input type="text" class="form-control input-sm"
											name="dataOfIssues" id="dataOfIssues"
											ng-model="transQuot.dataOfIssues" placeholder='dd/mm/yyyy'
											friendly-name="Date of Issue" validation="required"
											disabled="disabled" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>


								</div>
							</div>
							<div class="form-group" ng-if="edit">
								<label class="col-md-5 control-label">Customer Approved Date</label>
								<div class="col-md-7">
									 <ng-bs3-datepicker data-ng-model="transQuot.customerapprovedate"
										date-format="DD/MM/YYYY " disabled="disabled"/> 
										

								</div>
							</div>


							<div class="form-group">
								<label class="col-md-5 control-label">PHC Payer</label>
								<div class="col-md-7">
									<div class="input-group">
										<selectivity list="phcpayerList" property="transQuot.phcPayer"
											id="phcPayer_id" name="phcPayer_id"
											ng-model="transQuot.phcPayer" friendly-name="PhcPayer"
											nextvalue="thcjeapayer_id" form-name="transQuotForm"
											disabled="disabled"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('PHCPAYER')" style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>

								</div>
							</div>
							<div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label">Remarks</label>
								<div class="col-md-7 ">
									<textarea ng-model="transQuot.remarks"
										nextvalue="termsofshipment0"
										style="height: 70px; width: 220px;" id="remarks" rows="2"
										class="form-control"></textarea>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
					<!-- 		<div class="form-group">
								<label class="col-md-5 control-label">Payer</label>
								<div class="col-md-7">
									<div class="input-group">
										<selectivity list="payerList" property="transQuot.payerName"
											id="payerName_id" name="payerName_id"
											ng-model="transQuot.payerName" validation="required"
											friendly-name="Payer" form-name="transQuotForm"
											nextvalue="quotationType_id" disabled="disabled"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('PAYER')" style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>

								</div>
							</div> -->
							<div class="form-group ">
								<label class="col-md-5 control-label">Currency</label>
								<div class="col-md-7">
								<div class="input-group">
										<selectivity list="currencyList"
											property="transQuot.currencyCode" id="currency_id"
											ng-model="transQuot.currencyCode" name="currencyCode"
											validation="required" friendly-name="PHCPayer"
											form-name="transQuotForm" disabled="disabled"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('CURRENCY')" style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">THC JEA Payer</label>
								<div class="col-md-7">
									<selectivity list="phcpayerList"
										property="transQuot.thcjeapayer" id="thcjeapayer_id"
										name="thcjeapayer_id" ng-model="transQuot.thcjeapayer"
										nextvalue="thcuqrpayer_id" friendly-name="PHCPayer"
										form-name="transQuotForm" disabled="disabled"></selectivity>


								</div>
							</div>
							 
							
							<div class="form-group"
								ng-show="transQuot.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<!-- <multiselectivity list="vesselList" property="transQuot.vessel"
										id="vessel_id" name="vessel_id" ng-model="transQuot.vessel"
										 friendly-name="Vessel"
										form-name="transQuotForm"></multiselectivity> -->
									<div id="vessel_id"></div>

								</div>
							</div>
							
							<div class="form-group"
								ng-show="transQuot.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">TEUS</label>
								<div class="col-md-7">								   
									<input type="text"
									ng-model="transQuot.teus" id="teus"  
									class="form-control input-sm text-right"
									ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"> 
									 
									</div>
								</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Freight Status</label>
								<div class="col-md-7 ">
									<input type="text" class="form-control input-sm" id="SOC"
										value="SOC" disabled>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Exchange Rate</label>
								<div class="col-md-7">
									<label class="text-left control-label">1</label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">THC UQR Payer</label>
								<div class="col-md-7">
									<selectivity list="phcpayerList"
										property="transQuot.thcuqrpayer" id="thcuqrpayer_id"
										name="thcuqrpayer_id" ng-model="transQuot.thcuqrpayer"
										nextvalue="remarks" friendly-name="PHCPayer"
										form-name="transQuotForm" disabled="disabled"></selectivity>


								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Sub Slot</label>
								<div class="col-md-7">
									<selectivity list="slotList"
										property="transQuot.subslot" id="subslot_id"
										name="subslot_id" ng-model="transQuot.subslot"
										object="subslot" friendly-name="Quotation Type"
										 form-name="transQuotForm"
										disabled="disabled"></selectivity>


								</div>
							</div>
							
							<div class="form-group"
								ng-show="transQuot.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<!-- 	<multiselectivity list="voyageList" property="transQuot.voyage"
										id="voyage_id" name="voyage_id" ng-model="transQuot.voyage"
										friendly-name="Voyage" form-name="transQuotForm"></multiselectivity> -->

									<div id="voyage_id"></div>
								</div>
							</div>
							
							<div class="form-group"
								ng-show="transQuot.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Projected Volume</label>
								<div class="col-md-7">								   
									<input type="text"
									ng-model="transQuot.projVolume" id="projVolume"  
									class="form-control input-sm text-right"> 
									 
									</div>
								</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Payment Terms</label>
							<div class="col-md-7">
								<label class="text-left control-label">{{transQuot.paymentTerms}}</label>

							</div>
						</div>
						<div class="form-group ">
							<label for="inputPassword" class="col-md-5 control-label">Quotation
								Type</label>
							<div class="col-md-7 ">
								<div class="input-group">
									<selectivity list="quotationTypeList"
										property="transQuot.quotationType" id="quotationType_id"
										name="quotationType_id" ng-model="transQuot.quotationType"
										object="quotationType" friendly-name="Quotation Type"
										validation="required" form-name="transQuotForm"
										nextvalue="phcPayer_id" disabled="disabled"></selectivity>

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('QUOTYPE')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
								</div>

							</div>
						</div>

						<div class="form-group">

							<label class="col-md-2 control-label"> </label>
							<div class="col-md-7">
								<div class="input-group">
									<label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="transQuot.allinrate"
										ng-disabled="disabled"> <i></i>
									</label> <label class="control-label">All In Rate </label>
								</div>
							</div>
						</div>
						<div class="form-group" ng-if="userId=='E046' || userId=='M001'">

							<label class="col-md-2 control-label"> </label>
							<div class="col-md-7">
								<div class="input-group">
									<label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="transQuot.isprivate"
										ng-disabled="disabled"> <i></i>
									</label> <label class="control-label">Private</label>
								</div>
							</div>
						</div>
						<div class="form-group" >
							
							<label class="col-md-2 control-label"> </label>
								<div class="col-md-7">
								<div class="input-group">
									<label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="transQuot.pcsInvoice"  
										ng-disabled="disabled"> <i></i>
								</label>
								<label class="control-label">PCS Quote</label>
								</div>
								</div>
							</div>
							
							<div class="form-group">

							<label class="col-md-2 control-label"> </label>
							<div class="col-md-7">
								<div class="input-group">
									<label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="transQuot.prmoc"
										ng-disabled="disabled"> <i></i>
									</label> <label class="control-label">PRMOC </label>
								</div>
							</div>
						</div>
						
						<div class="form-group">

							<label class="col-md-2 control-label"> </label>
							<div class="col-md-7">
								<div class="input-group">
									<label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="transQuot.tsJalAc"
										ng-disabled="disabled"> <i></i>
									</label> <label class="control-label">T/S ON CUSTOMER ACCOUNT</label>
								</div>
							</div>
						</div>
							<div class="form-group"
								>
								<label class="col-md-5 control-label">Container Type</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="containerTypeList" property="transQuot.containerType"
										id="containerType_id" ng-model="transQuot.containerType" name="containerType_id"
										friendly-name="containerType" form-name="transQuotForm"
										nextvalue="phcPayer_id" disabled="disabled"></selectivity>

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('ContainerType')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>

							</div>
							<div class="form-group"
								>
								<label class="col-md-5 control-label">Container Type Billing</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="containerTypeBillingList" property="transQuot.containerTypeBilling"
										id="containerType_id_Billing" ng-model="transQuot.containerTypeBilling" name="containerType_id_Billing"
										friendly-name="containerTypeBilling" form-name="transQuotForm"
										nextvalue="phcPayer_id" disabled="disabled"></selectivity>

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('ContainerTypeBilling')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>

							</div>
					</div>
				</div>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-6 col-lg-6">
					
					<div class="form-group" >							
							<label class="col-md-3 control-label">File Upload </label>
								<div class="col-md-7">
								<div class="input-group">
								 <input type="file" class="form-control btn-primary" name="excelfile"
								  onchange="angular.element(this).scope().uploadFile(this)" />
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
					</div>
					<div class="col-sm-12 col-md-6 col-lg-6">
						<div class="" ng-repeat="(tIndex, filelist) in transQuot.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.quotation!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											</div>
											
											<div ng-if="filelist.quotation==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete File" >
											<i class="fa fa-trash"></i>
										</button>
											</div>
							
							</div>
					</div>
					</div>
				<div class="">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1"></th>
								<th colspan=1 class="width_10 text-center">Terms Of
									Shipment</th>
								<th colspan=1 class="width_9 text-center">POL</th>
								<th class="width_20 text-center" colspan="3">POT</th>
								<th></th>
								<th colspan=1 class=" width_9 text-center">FPOD</th>
								<th colspan=1 class="width_10 text-center">VALID FROM</th>
								<th colspan=1 class="width_10 text-center">VALID TILL</th>
								<th colspan=1 class="width_1"></th>
								<th colspan=1 class="width_1"></th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in transQuot.chargesDetails"
							ng-controller="transquottableCtrl">
							<tr>
								<td class=" width_1 text-center"><label
									class="i-checks m-b-none"> <input type="checkbox"
										ng-model="row.select" id="section{{trIndex}}"
										ng-disabled="disabled"> <i></i>
								</label></td>
								<td class=" width_10">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="termsofshipmentList"
												property="row.termsofshipment"
												id="termsofshipment{{trIndex}}" nextvalue="pol{{trIndex}}"
												ng-model="row.termsofshipment" validation="required"
												name="termsofshipment{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(Terms Of Shipment )'}}"
												form-name="transQuotForm" disabled="disabled"></selectivity>


										</div>
									</div>
								</td>
								<td class=" width_9">
									<div class="row">
										<div class="col-xs-12">


											<selectivity list="portList" property="row.pol"
												id="pol{{trIndex}}" ng-model="row.pol" validation="required"
												name="pol{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(POL)'}}"
												form-name="transQuotForm" disabled="disabled"></selectivity>



										</div>
									</div>
								</td>
								<td colspan=2 class="width_20">
									<div class="row">
										<div
											ng-class="{'col-xs-12':row.potList.length==1,'col-xs-6':row.potList.length==2,'col-xs-4':row.potList.length==3,'col-xs-3':row.potList.length==4,'col-xs-2':row.potList.length==5,'col-xs-1':row.potList.length>=6}"
											ng-repeat="(portIndex, pot) in row.potList"
											ng-controller="transQuottablepotCtrl">


											<selectivity list="portpotList" property="pot.pot"
												id="pot{{portIndex}}{{trIndex}}" ng-model="pot.pot"
												validation="required" name="pot{{portIndex}}{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(POT'+portIndex+')'}}"
												form-name="transQuotForm" disabled="disabled"></selectivity>




										</div>
									</div>
								</td>
								<td class="width_1">

									<button ng-click="addPort(row.potList,trIndex)"
										class="btn btn-sm btn-primary" type="button"
										tooltip="Add Port" ng-disabled="disabled">
										<i class="fa  fa-anchor"></i>
									</button>
								</td>
								<td class="width_1">
									<button ng-click="removePort(row.potList,trIndex)"
										class="btn btn-sm btn-primary" type="button"
										tooltip="Add Port" ng-disabled="disabled">
										<i class="fa  fa-trash"></i>
									</button>
								</td>
								<td class=" width_9">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="portList" property="row.fpod"
												id="fpod{{trIndex}}" ng-model="row.fpod"
												validation="required" name="fpod{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(FPOD)'}}"
												form-name="transQuotForm" disabled="disabled"></selectivity>




										</div>
									</div>
								</td>
								<td class=" width_10">
									<div class="row">
										<div class="col-xs-12">
											<div class="input-group input-append date"
												id="subValidfromDate{{trIndex}}">
												<input type="text" class="form-control input-sm"
													name="subValidfrom{{trIndex}}" id="subValidfrom{{trIndex}}"
													friendly-name="{{ 'Row' + ($index+1) + '(VALID FROM)'}}"
													ng-model="row.subValidfroms" placeholder='dd/mm/yyyy'
													ng-disabled="disabled" validation="date_picker" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>
								</td>
								<td class=" width_10">
									<div class="row">
										<div class="col-xs-12">
											<div class="input-group input-append date"
												id="subValidToDate{{trIndex}}">
												<input type="text" class="form-control input-sm"
													name="subValidTo{{trIndex}}" id="subValidTo{{trIndex}}"
													friendly-name="{{ 'Row' + ($index+1) + '(VALID TILL)'}}"
													ng-model="row.subValidTos" placeholder='dd/mm/yyyy'
													validation="date_picker" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>
								</td>
								<td>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges" >
										<i class="fa fa-bolt"></i>
									</button>

								</td>

								<td class=" width_1">
									<button ng-click="copyQuot(trIndex,row)" ng-if="trIndex!=0"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Copy" ng-disabled="disabled">
										<i class="fa fa-copyright"></i>
									</button>
								</td>

							</tr>
								<tr>
								
								<td><b>REMARKS</b></td>
								<td colspan="2"><textarea ng-model="row.tremarks"
										id="tremarks" rows="2" class="form-control"></textarea></td>
	
								<td ng-if="companydetails.text=='C0001'"><b>PRICING REFERENCE</b></td>
								<td colspan="2" ng-if="companydetails.text=='C0001'"><textarea ng-model="row.pricingremarks" 
										id="pricingremarks" rows="2" class="form-control"></textarea></td>
										
											
          
          
          
							</tr>
							<tr>
								<td colspan="2"><b>LUMP SUM</b></td>
								<td colspan="1">QTY-1<input type="text" ng-model="row.qty1"
									id="qty1" class="form-control text-right"></td>
								<td colspan="1">RATE-1<input type="text"
									ng-model="row.rate1" id="rate1" class="form-control text-right"></td>
								<td colspan="1">QTY-2<input type="text" ng-model="row.qty2"
									id="qty2" class="form-control text-right"></td>
								<td colspan="2">RATE-2<input type="text"
									ng-model="row.rate2" id="rate2" class="form-control text-right"></td>
								<td colspan="1">QTY-3<input type="text" ng-model="row.qty3"
									id="qty3" class="form-control text-right"></td>
								<td colspan="1">RATE-3<input type="text"
									ng-model="row.rate3" id="rate3" class="form-control text-right"></td>
							</tr>
							<tr>
								<td colspan="10">

									<div id="handsondiv{{trIndex}}" style="display: block"
										ng-show="addindex==trIndex">
										<table>
											<thead>
												<tr>
													<th colspan="2">Service</th>
													<th colspan="5"></th>
													<th colspan="2">Rate Approval</th>
												</tr>
											</thead>
											<tr>
												<td colspan="2" valign="top" class="width_9">

													<div class="form-group ">

														<div class="col-md-12 ">
 

															<div id="service0{{trIndex}}"
																class="selectivity-input example-input selectivity-slot service_sel"
																style="z-index: 10000000000000;">
																<div class="selectivity-single-select">
																	<input type="text"
																		class="selectivity-single-select-input"
																		ng-model="quotation.mloshtname">
																	<div class="selectivity-single-result-container">
																		<div class="selectivity-placeholder"></div>
																	</div>
																	<i class="fa fa-sort-desc selectivity-caret"></i>
																</div>
															</div>
														</div>
													</div> <br>

												</td>

												<td colspan="6"><div
														style="width: 100%; padding-left: 4px; height: 200px; overflow: inherit; z-index: 9999999;">

														<div id="handson0{{trIndex}}" class="handsontable"></div>
													</div> <br></td>
													<td colspan="2" class=" width_1 text-center"><label
									class="i-checks m-b-none"> <input type="checkbox" 
										  id="servicecompany0{{trIndex}}"
									 > <i></i>
								</label></td>

											</tr>
											<tr ng-repeat="(portIndex, pot) in row.potList">
												<td colspan="2" valign="top" class="width_9">

													<div class="form-group ">

														<div class="col-md-12 ">
															<div id="service{{portIndex+1}}{{trIndex}}"
																class="selectivity-input example-input selectivity-slot service_sel">
																<div class="selectivity-single-select">
																	<input type="text"
																		class="selectivity-single-select-input"
																		ng-model="quotation.mloshtname">
																	<div class="selectivity-single-result-container">
																		<div class="selectivity-placeholder"></div>
																	</div>
																	<i class="fa fa-sort-desc selectivity-caret"></i>
																</div>
															</div>
														</div>
													</div> <br>

												</td>

												<td colspan="5">
													<div
														style="width: 100%; padding-left: 4px; height: 200px; overflow: inherit; z-index: portIndex +1;">

														<div id="handson{{portIndex+1}}{{trIndex}}"
															class="handsontable"></div>
													</div>


												</td>
													<td colspan="2" class=" width_1 text-center"><label
									class="i-checks m-b-none"> <input type="checkbox" 
										  id="servicecompany{{portIndex+1}}{{trIndex}}"
									 > <i></i>
								</label></td>

											</tr>
											<tr>
												<td colspan="2"></td>
												<td colspan="7">
													<div id="handsonresult{{trIndex}}" class="handsontable"
														style="width: 100%; height: 200px; overflow: inherit; z-index: 99;"></div>
												</td>
											</tr>
										</table>




									</div>
								</td>
							</tr>
						</tbody>
					</table>
					<div class="padding-right-5">
						<button ng-click="addRow()" class="btn btn-sm btn-info"
							tooltip="Add Row" ng-disabled="subForm.$invalid" type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeRow()" class="btn btn-sm btn-danger"
							type="button" tooltip="Delete">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div>
				</div>
				<div>
					<span style="color: red">* PHC Payer means to whom PHC+THC
						charges to be billed<br> * PHC +THC includes for all ports
						involved( Eg (JEA + UMQ))
					</span>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="submit(transQuotForm)" id="quotationsave">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" type="button" ng-if="edit"
											ng-click="updatesubmit(transQuotForm)">
											<i class="fa fa-save"></i> Update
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
<div class="modal-header"> Transshipment Quotation Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='Transshipment Quotation Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/Transshipment_Quotation_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>

<script type="text/ng-template" id="quotationConfirmation">
 <div class="modal-header" style="    text-align: center;
    font-size: 17px;
    color: white;
    background-color: #08082c;
    border-radius: 5px 5px 0px 0px;"> Confirmation</div>
  <div class="row">
   <div class="col-lg-11" style=" margin-top:40px; margin-left: 10px;
    padding: 10px;
    text-align: center;
    font-size: 15px;">
Quotation Number:{{quoNumber}} already exist,kindly proceed to process.  
   </div> 
  </div>
  <div class="modal-footer" style="text-align:center;">
   <button class="btn btn-info" type="button" ng-click="save()">Yes</button>
   <button class="btn btn-danger" ng-click="closeDialog()">No</button>
  <div id="btnRowDivIdsamp"> </div>
  </div>
  </div>
 </script>
