<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="quotationForm" class="form-horizontal" novalidate>
				<div ng-if="quotation.isDraft=='N'">
					<div class="row book-widget-row">

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">Type<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="TypeList" property="quotation.type"
											id="type" ng-model="quotation.type" name="type"
											disabled="true" friendly-name="type"
											form-name="quotationForm" validation="required"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">Slot Operator<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="slotOperatorList" disabled="true"
											property="quotation.operatorCode" id="operator_id"
											ng-model="quotation.operatorCode" name="operator_id"
											friendly-name="Slot Operator" form-name="quotationForm"
											validation="required"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">Contract Type<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="contractList" property="quotation.option"
											disabled="true" id="option" ng-model="quotation.option"
											name="option" friendly-name="DF terms"
											form-name="quotationForm" validation="required"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Service<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="sectorList" property="quotation.service"
											id="service" ng-model="quotation.service" name="service"
											friendly-name="Service" form-name="quotationForm"
											validation="required" disabled="true"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"
										ng-if="quotation.type==''">Customer<span
										style="color: red;">*</span></label> <label
										class="col-md-5 control-label" ng-if="quotation.type=='2'">Customer<span
										style="color: red;">*</span></label> <label
										class="col-md-5 control-label" ng-if="quotation.type=='1'">Supplier<span
										style="color: red;">*</span></label> <label
										class="col-md-5 control-label" ng-if="quotation.type=='3'">Sub slot<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="customerList" property="quotation.customer"
											id="customer" ng-model="quotation.customer" name="customer"
											friendly-name="Customer" form-name="quotationForm"
											disabled="true" validation="required"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3"
							ng-if="quotation.type=='2' || quotation.type == '3'">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Payer<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="payerList" property="quotation.payerCode"
											id="payerCode" ng-model="quotation.payerCode"
											name="payerCode" friendly-name="Payer"
											form-name="quotationForm" disabled="true"
											validation="required"></selectivity>

									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">Valid From <span
										style="color: red;">*</span></label>
									<div class="col-md-7 inputGroupContainer">


										<div class='input-group date datetimepick'>
											<ng-bs3-datepicker data-ng-model="quotation.validFrom"
												id="validFrom" name="validFrom" disabled="true"
												friendly-name="Vallid From date" />
											</span>
										</div>

									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Valid Till <span
										style="color: red;">*</span></label>
									<div class="col-md-7 inputGroupContainer">


										<div class='input-group date datetimepick'>
											<ng-bs3-datepicker data-ng-model="quotation.validTill"
												disabled="true" id="validTill" name="validTill"
												friendly-name="Till date" />
										</div>
									</div>
								</div>
							</fieldset>
						</div>


					</div>

					<div class="row book-widget-row">

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">DF Quantity<span
										style="color: red;">*</span></label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control text-right"
											name="dfTeus" id="dfTeus" ng-model="quotation.dfTeus"
											form-name="quotationForm" friendly-name="DF Quantity"
											validation="required" ng-blur="teusChange(quotation.dfTeus)" disabled="true"/>

									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">DF Rate<span
										style="color: red;">*</span></label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control text-right"
											name="dfRate" id="dfRate" ng-model="quotation.dfRate"
											form-name="quotationForm" friendly-name="DF Rate"
											validation="required" ng-blur="rateChange(quotation.dfRate)" disabled="true"/>

									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Total value of DF<span
										style="color: red;">*</span></label>
									<div class="col-md-7 inputGroupContainer">



										<input type="text" class="form-control text-right"
											disabled="true" name="dfAmount" id="dfAmount"
											ng-model="quotation.dfAmount" validation="required"
											ng-blur="rateChange(quotation.dfAmount)" />

									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">Start Port<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="polList" property="quotation.sport"
											id="sport" ng-model="quotation.sport" name="sport" validation="required"
											friendly-name="Start Port" form-name="quotationForm" disabled="true"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>

				</div>
				<div ng-if="quotation.isDraft !='N'">
					<div class="row book-widget-row">

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">Type<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="TypeList" property="quotation.type"
											id="type" ng-model="quotation.type" name="type"
											friendly-name="type" form-name="quotationForm"
											validation="required"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">Slot Operator<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="slotOperatorList"
											property="quotation.operatorCode" id="operator_id"
											ng-model="quotation.operatorCode" name="operator_id"
											friendly-name="Slot Operator" form-name="quotationForm"
											validation="required"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">Contract Type<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="contractList" property="quotation.option"
											id="option" ng-model="quotation.option" name="option"
											friendly-name="DF terms" form-name="quotationForm"
											validation="required"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Service<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="sectorList" property="quotation.service"
											id="service" ng-model="quotation.service" name="service"
											friendly-name="Service" form-name="quotationForm"
											validation="required"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"
										ng-if="quotation.type==''">Customer<span
										style="color: red;">*</span></label> <label
										class="col-md-5 control-label" ng-if="quotation.type=='2'">Customer<span
										style="color: red;">*</span></label> <label
										class="col-md-5 control-label" ng-if="quotation.type=='1'">Supplier<span
										style="color: red;">*</span></label> <label
										class="col-md-5 control-label" ng-if="quotation.type=='3'">Sub slot<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="customerList" property="quotation.customer"
											id="customer" ng-model="quotation.customer" name="customer"
											friendly-name="Customer" form-name="quotationForm"
											validation="required"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3"
							ng-if="quotation.type=='2' || quotation.type == '3'">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Payer<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="payerList" property="quotation.payerCode"
											id="payerCode" ng-model="quotation.payerCode"
											name="payerCode" friendly-name="Payer"
											form-name="quotationForm" validation="required"></selectivity>

									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">Valid From <span
										style="color: red;">*</span></label>
									<div class="col-md-7 inputGroupContainer">


										<div class='input-group date datetimepick'>
											<ng-bs3-datepicker data-ng-model="quotation.validFrom"
												id="validFrom" name="validFrom"
												friendly-name="Vallid From date" />
											</span>
										</div>

									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Valid Till <span
										style="color: red;">*</span></label>
									<div class="col-md-7 inputGroupContainer">


										<div class='input-group date datetimepick'>
											<ng-bs3-datepicker data-ng-model="quotation.validTill"
												id="validTill" name="validTill" friendly-name="Till date" />
										</div>
									</div>
								</div>
							</fieldset>
						</div>


					</div>

					<div class="row book-widget-row">

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">DF Quantity<span
										style="color: red;">*</span></label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control text-right"
											name="dfTeus" id="dfTeus" ng-model="quotation.dfTeus"
											form-name="quotationForm" friendly-name="DF Quantity"
											validation="required" ng-blur="teusChange(quotation.dfTeus)" />

									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">DF Rate<span
										style="color: red;">*</span></label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control text-right"
											name="dfRate" id="dfRate" ng-model="quotation.dfRate"
											form-name="quotationForm" friendly-name="DF Rate"
											validation="required" ng-blur="rateChange(quotation.dfRate)" />

									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Total value of DF<span
										style="color: red;">*</span></label>
									<div class="col-md-7 inputGroupContainer">



										<input type="text" class="form-control text-right"
											disabled="true" name="dfAmount" id="dfAmount"
											ng-model="quotation.dfAmount" validation="required"
											ng-blur="rateChange(quotation.dfAmount)" />

									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label">Start Port<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="polList" property="quotation.sport"
											id="sport" ng-model="quotation.sport" name="sport" validation="required"
											friendly-name="Start Port" form-name="quotationForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</div>
				<div class="row book-widget-row">

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="quotation.vesselId"
										id="vesselId" ng-model="quotation.vesselId" name="vesselId"
										friendly-name="Vessel" form-name="quotationForm" ></selectivity>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Voyage</label>
							<div class="col-md-7">
								<selectivity list="voyageList" property="quotation.voyage"
									id="voyage" ng-model="quotation.voyage" name="voyage"
									friendly-name="voyage" form-name="quotationForm" ></selectivity>
							</div>
						</div>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Sailing Date</label>
							<div class="col-md-7">
								<div class='input-group date datetimepick'>
									<ng-bs3-datepicker data-ng-model="quotation.sailingDate"
										id="sailingDate" name="sailingDate"
										friendly-name="Sailing date" disabled/>
									</span>
								</div>
							</div>
						</div>

					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">File Upload </label>
								<div class="col-md-7">
									<div class="input-group">
										<input type="file" class="form-control btn-primary" multiple
											class="form-control input-sm" name="excelfile"
											onchange="angular.element(this).scope().uploadFile(this)" />
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File">
												<i class="fa fa-plus"></i>
											</button>
										</span>
									</div>
								</div>
							</div>

							<div class="" ng-repeat="(tIndex, filelist) in quotation.files"
								style="margin-left: 10%;">
								<a id="tbnewExport{{tIndex}}" style="display: none"
									href="{{filePathdata}}/{{filelist.filename}}"
									download="{{filelist.filename}}"></a>
								<div ng-if="filelist.quotation!=''">
									{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
										style="color: green">{{filelist.filename}}</a>
									<button class="btn btn-default input-sm" type="button"
										ng-click="deleteuploadfiles(filelist.filename)"
										data-toggle="tooltip" title="Delete file">
										<i class="fa fa-trash"></i>
									</button>
								</div>
								<div ng-if="filelist.quotation==''">
									{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
									<button class="btn btn-default input-sm" type="button"
										ng-click="deleteuploadfiles(filelist.filename)"
										data-toggle="tooltip" title="Delete file">
										<i class="fa fa-trash"></i>
									</button>
								</div>
							</div>
						</fieldset>
					</div>
				</div>

				<div class="" ng-if="quotation.isDraft=='N'">
					<table class="table table-striped b-t b-light">
						<tr>
							<th colspan=1></th>
							<!-- <th colspan=1 class="width_13 text-center">SERVICE<span
											style="color: red;">*</span></th> -->

							<!-- <th colspan=1 class="width_10 text-center">Voyage<span
											style="color: red;">*</span></th> -->

							<th colspan=1 class="width_10 text-center"
								ng-show="!disableIfEmpty">POL ISO<span style="color: red;">*</span></th>
							<th colspan=1 class="width_10 text-center"
								ng-show="!disableIfEmpty">POD ISO<span style="color: red;">*</span></th>

							<th colspan=1 class="width_10 text-center"
								ng-show="disableIfEmpty">POL<span style="color: red;">*</span></th>
							<th colspan=1 class="width_10 text-center"
								ng-show="disableIfEmpty">POD<span style="color: red;">*</span></th>
							<th colspan=1 class="width_10 text-center">Allocation</th>
							<th colspan=1 class="width_10 text-center">Weight Per TEU</th>
							<th colspan=1 class="width_10 text-center">Excess rate Laden</th>
							<th colspan=1 class="width_10 text-center">Excess rate MTY</th>

							<!-- <th colspan=1 class=" width_10 text-center" ng-if="quotation.type=='2'">Payer<span
								style="color: red;">*</span></th> -->



						</tr>
						<tbody ng-repeat="(trIndex, row) in quotation.chargesDetails"
							ng-controller="deadFreightQuotTblCtrl">
							<tr>
								<td class="width_1"><label class="i-checks m-b-none">
										<input type="checkbox" ng-model="row.select"
										id="section{{trIndex}}"> <i></i>
								</label></td>


								<td class="width_10" ng-show="!disableIfEmpty"><selectivity
										list="portIsoList" property="row.polIso"
										id="polIso{{trIndex}}" ng-model="row.polIso"
										name="polIso{{trIndex}}" disabled="true"
										friendly-name="{{ 'Row' + ($index+1) + '(POLISO)'}}"
										form-name="quotationForm"></selectivity></td>

								<td class="width_10" ng-show="!disableIfEmpty"><selectivity
										list="portIsoList" property="row.podIso"
										id="podIso{{trIndex}}" ng-model="row.podIso"
										name="podIso{{trIndex}}" disabled="true"
										friendly-name="{{ 'Row' + ($index+1) + '(PODISO)'}}"
										form-name="quotationForm"></selectivity></td>

								<td class="width_10" ng-show="disableIfEmpty"><selectivity
										list="polList" property="row.pol" id="pol{{trIndex}}"
										ng-model="row.pol" name="pol{{trIndex}}" disabled="true"
										friendly-name="{{ 'Row' + ($index+1) + '(POL)'}}"
										form-name="quotationForm"></selectivity></td>

								<td class="width_10" ng-show="disableIfEmpty"><selectivity
										list="polList" property="row.pod" id="pod{{trIndex}}"
										ng-model="row.pod" name="pod{{trIndex}}" disabled="true"
										friendly-name="{{ 'Row' + ($index+1) + '(POD)'}}"
										form-name="quotationForm"></selectivity></td>

								<td><input type="text" class="form-control text-right"
									name="alloc{{trIndex}}" id="alloc{{trIndex}}" disabled="true"
									friendly-name="{{ 'Row' + ($index+1) + '(DF Allocs'}}"
									ng-model="row.alloctw" /></td>

								<td><input type="text" class="form-control text-right"
									name="dfptw{{trIndex}}" id="dfptw{{trIndex}}" disabled="true"
									friendly-name="{{ 'Row' + ($index+1) + '(DF PTWs'}}"
									ng-model="row.dfptw" /></td>

								<td><input type="text" class="form-control text-right"
									name="ldnRate{{trIndex}}" id="ldnRate{{trIndex}}"
									disabled="true"
									friendly-name="{{ 'Row' + ($index+1) + '(DF LDNRATEs'}}"
									ng-model="row.ldnRate" /></td>

								<td><input type="text" class="form-control text-right"
									name="mtyRate{{trIndex}}" id="mtyRate{{trIndex}}"
									disabled="true"
									friendly-name="{{ 'Row' + ($index+1) + '(DF MTYRATEs'}}"
									ng-model="row.mtyRate" /></td>


								<!-- <td class="width_15" ng-if="quotation.type=='2'"><selectivity list="payerList" 
										property="row.payercode" id="payercode{{trIndex}}" disabled="true"
										ng-model="row.payercode" validation="required"
										name="payercode{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Sector)'}}"
										form-name="quotationForm"></selectivity></td> -->
								<td class=" width_1">
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td>
								<td class=" width_1">
									<button
										ng-click="copyQuot(trIndex,row,quotation.chargesDetails)"
										ng-if="trIndex!=0" class="btn btn-sm  btn-primary"
										type="button" data-toggle="tooltip" title="Copy"
										ng-disabled="row.disabled">
										<i class="fa fa-copyright"></i>
									</button>
								</td>




							</tr>



							<tr>
								<td colspan="7">
									<div id="handsondiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div ng-if="row.sizeFlag" 
											style="width: 100%; height: 150px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"></div>
										</div>
										<div ng-if="!row.sizeFlag" 
											style="width: 100%; height: 400px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"></div>
										</div>
<!-- 										<div -->
<!-- 											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;"> -->
<!-- 											<div id="handsonweight{{trIndex}}" class="handsontable"></div> -->
<!-- 										</div> -->
									</div>
								</td>
							</tr>
						</tbody>
					</table>
					<button ng-click="addRow(table)" class="btn btn-sm btn-info"
						type="button">
						<i class="fa fa-plus"></i>
					</button>
					<button ng-click="removeRow(table)" class="btn btn-sm btn-danger"
						type="button">
						<i class="fa  fa-trash-o"></i>
					</button>
				</div>


				<div class="" ng-if="quotation.isDraft !='N'">
					<table class="table table-striped b-t b-light">
						<tr>
							<th colspan=1></th>
							<!-- <th colspan=1 class="width_13 text-center">SERVICE<span
											style="color: red;">*</span></th> -->
							<!-- <th colspan=1 class="width_10 text-center">Voyage<span
											style="color: red;">*</span></th> -->



							<th colspan=1 class="width_10 text-center"
								ng-show="!disableIfEmpty">POL ISO<span style="color: red;">*</span></th>
							<th colspan=1 class="width_10 text-center"
								ng-show="!disableIfEmpty">POD ISO<span style="color: red;">*</span></th>

							<th colspan=1 class="width_10 text-center"
								ng-show="disableIfEmpty">POL<span style="color: red;">*</span></th>
							<th colspan=1 class="width_10 text-center"
								ng-show="disableIfEmpty">POD<span style="color: red;">*</span></th>
							<th colspan=1 class="width_10 text-center">Allocation</th>
							<th colspan=1 class="width_10 text-center">Weight Per TEU</th>
							<th colspan=1 class="width_10 text-center">Excess rate Laden</th>
							<th colspan=1 class="width_10 text-center">Excess rate MTY</th>
							<!-- <th colspan=1 class=" width_10 text-center" ng-if="quotation.type=='2'">Payer<span
								style="color: red;">*</span></th> -->



						</tr>
						<tbody ng-repeat="(trIndex, row) in quotation.chargesDetails"
							ng-controller="deadFreightQuotTblCtrl">
							<tr>
								<td class="width_1"><label class="i-checks m-b-none">
										<input type="checkbox" ng-model="row.select"
										id="section{{trIndex}}"> <i></i>
								</label></td>

								<td class="width_10" ng-show="!disableIfEmpty"><selectivity
										list="portIsoList" property="row.polIso"
										id="polIso{{trIndex}}" ng-model="row.polIso"
										name="polIso{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(POLISO)'}}"
										form-name="quotationForm"></selectivity></td>

								<td class="width_10" ng-show="!disableIfEmpty"><selectivity
										list="portIsoList" property="row.podIso"
										id="podIso{{trIndex}}" ng-model="row.podIso"
										name="podIso{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(PODISO)'}}"
										form-name="quotationForm"></selectivity></td>

								<td class="width_10" ng-show="disableIfEmpty"><selectivity
										list="polList" property="row.pol" id="pol{{trIndex}}"
										ng-model="row.pol" name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(POL)'}}"
										form-name="quotationForm"></selectivity></td>

								<td class="width_10" ng-show="disableIfEmpty"><selectivity
										list="polList" property="row.pod" id="pod{{trIndex}}"
										ng-model="row.pod" name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(POD)'}}"
										form-name="quotationForm"></selectivity></td>

								<td><input type="text" class="form-control text-right"
									name="alloc{{trIndex}}" id="alloc{{trIndex}}"
									friendly-name="{{ 'Row' + ($index+1) + '(DF Allocs'}}"
									ng-model="row.alloctw" /></td>

								<td><input type="text" class="form-control text-right"
									name="dfptw{{trIndex}}" id="dfptw{{trIndex}}"
									friendly-name="{{ 'Row' + ($index+1) + '(DF PTWs'}}"
									ng-model="row.dfptw" /></td>

								<td><input type="text" class="form-control text-right"
									name="ldnRate{{trIndex}}" id="ldnRate{{trIndex}}"
									friendly-name="{{ 'Row' + ($index+1) + '(DF LDNRATEs'}}"
									ng-model="row.ldnRate" /></td>

								<td><input type="text" class="form-control text-right"
									name="mtyRate{{trIndex}}" id="mtyRate{{trIndex}}"
									friendly-name="{{ 'Row' + ($index+1) + '(DF MTYRATEs'}}"
									ng-model="row.mtyRate" /></td>

								<!-- <td class="width_15" ng-if="quotation.type=='2'"><selectivity list="payerList" 
										property="row.payercode" id="payercode{{trIndex}}"
										ng-model="row.payercode" validation="required"
										name="payercode{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Sector)'}}"
										form-name="quotationForm"></selectivity></td> -->

								<td class=" width_1">
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td>
								<td class=" width_1">
									<button
										ng-click="copyQuot(trIndex,row,quotation.chargesDetails)"
										ng-if="trIndex!=0" class="btn btn-sm  btn-primary"
										type="button" data-toggle="tooltip" title="Copy"
										ng-disabled="row.disabled">
										<i class="fa fa-copyright"></i>
									</button>
								</td>



							</tr>



							<tr>
								<td colspan="7">
									<div id="handsondiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div ng-if="row.sizeFlag" 
											style="width: 100%; height: 150px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"></div>
										</div>
										<div ng-if="!row.sizeFlag" 
											style="width: 100%; height: 150px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"></div>
										</div>
<!-- 										<div -->
<!-- 											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;"> -->
<!-- 											<div id="handsonweight{{trIndex}}" class="handsontable"></div> -->
<!-- 										</div> -->
									</div>
								</td>
							</tr>
						</tbody>
					</table>
					<button ng-click="addRow(table)" class="btn btn-sm btn-info"
						type="button">
						<i class="fa fa-plus"></i>
					</button>
					<button ng-click="removeRow(table)" class="btn btn-sm btn-danger"
						type="button">
						<i class="fa  fa-trash-o"></i>
					</button>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<security:authorize access="hasRole('${form_code}_${advice}')">
											<button class="btn btn-success" type="button" ng-if="!edit"
												ng-click="saveDraft()">
												<i class="fa fa-save"></i>Save
											</button>
										</security:authorize>
										<%-- <security:authorize
											access="hasRole('${form_code}_${correction_approve}')">
											<button class="btn btn-success" type="button" ng-if="!edit"
												ng-click="save()">
												<i class="fa fa-save"></i> Save
											</button>
										</security:authorize> --%>

										<button class="btn btn-success" type="button"
											ng-if="edit && quotation.isDraft=='Y'" ng-click="update()">
											<i class="fa fa-save"></i> Update
										</button>
										<security:authorize
											access="hasRole('${form_code}_${approve}')">
											<button class="btn btn-success" type="button" style="background-color: chocolate;color: black !important;font-family: system-ui;"
												ng-if="quotation.isDraft=='Y'" ng-click="updateAppr('CA')">
												<i class="fa fa-save"></i> Create DF Quote
											</button>
<!-- 											<button class="btn btn-success" type="button" -->
<!-- 												ng-if="quotation.isDraft=='Y'" ng-click="updateAppr('CA')"> -->
<!-- 												<i class="fa fa-save"></i> Create Excess Quote -->
<!-- 											</button> -->
										</security:authorize>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Cancel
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
</div>