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

							<div class="form-group">
								<label class="col-md-5 control-label">Type<span
											style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="TypeList" property="quotation.type"
										id="type" ng-model="quotation.type" name="type"
										friendly-name="type" form-name="quotationForm" validation="required" disabled="true"></selectivity>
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
										friendly-name="Slot Operator" form-name="quotationForm" validation="required" disabled="true"></selectivity>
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
										friendly-name="Contract Type" form-name="quotationForm" validation="required" disabled="true"></selectivity>
								</div>
							</div>
						</fieldset>


						<!-- <fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
																		
									<select id="pol" multiple="multiple"
										name="multiselect[]" ng-model="quotation.polhdr"
										ng-options="option.id as option.text for option in polhdrList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in polhdrList"
											value="{{getOptionId(option)}}"
											ng-selected="isOptionSelected(option)"
											data-ng-bind-template="{{quotation.polhdr}}"></option>
									</select>
								</div>
							</div>
						</fieldset> -->
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label">Remarks</label>
								<div class="col-md-7 ">
									<textarea ng-model="quotation.remarks" id="remarks" rows="2"
										class="form-control"></textarea>
								</div>
							</div>
						</fieldset>
					</div>

					<!-- <div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">								

									<select id="pod" multiple="multiple"
										name="multiselect[]" ng-model="quotation.podhdr"
										ng-options="option.id as option.text for option in podhdrList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in podhdrList"
											value="{{getOptionId(option)}}"
											ng-selected="isOptionSelected(option)"
											data-ng-bind-template="{{quotation.podhdr}}"></option>
									</select>
								</div>
							</div>
						</fieldset>
					</div> -->

				</div>

				<div class="row book-widget-row">

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
							<label class="col-md-5 control-label" ng-if="quotation.type==''">Party<span
											style="color: red;">*</span></label>
								<label class="col-md-5 control-label" ng-if="quotation.type=='1'">Supplier<span
											style="color: red;">*</span></label>
											<label class="col-md-5 control-label" ng-if="quotation.type=='2'">Party<span
											style="color: red;">*</span></label>
								<div class="col-md-7">
									<select ng-model="quotation.customer" multiple="multiple"
										id="mloshortname_id1" name="mloshortname_id1"
										ng-options="option.id as option.text for option in customerList" friendly-name="Party" validation="required" >
									</select>
									<!-- 									<selectivity list="customerList" property="quotation.customer" -->
									<!-- 										id="customer" ng-model="quotation.customer" name="customer" -->
									<!-- 										   form-name="quotationForm"></selectivity> -->
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<!-- <div class="form-group">
								<label class="col-md-5 control-label">Sector</label>
								<div class="col-md-7">
									<select ng-model="quotation.service" multiple="multiple"
										id="sector_id1" name="sector_id1"
										ng-options="option.id as option.text for option in sectorList">
									</select>
								</div>
							</div> -->
							<div class="form-group">
								<label class="col-md-5 control-label">Sector</label>
								<div class="col-md-7">
										<input type="text" class="form-control text-left"
										name="sector_id" id="sector_id" ng-model="quotation.serviceName" disabled/>
									</select>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">DF Type</label>
								<div class="col-md-7">
									<selectivity list="DFtypeList" property="quotation.dftype"
										id="dfType" ng-model="quotation.dftype" name="dfType"
										friendly-name="dfType" form-name="quotationForm" disabled="true"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>


					<div class="col-sm-12 col-md-3 col-lg-3">

						<div class="form-group">
							<label class="col-md-5 control-label"> BAF Involved </label>
							<div class="col-md-7">
								<selectivity list="BAFList" property="quotation.baf" id="baf"
									ng-model="quotation.baf" name="baf" friendly-name="BAF"
									form-name="quotationForm" disabled="true"></selectivity>
							</div>
						</div>
					</div>

				</div>

				<div class="row book-widget-row">

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Vessel<span
											style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="quotation.vesselId"
										id="vesselId" ng-model="quotation.vesselId" name="vesselId"
										friendly-name="Vessel" form-name="quotationForm" validation="required" disabled="true"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Voyage<span
											style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="quotation.voyage"
										id="voyage" ng-model="quotation.voyage" name="voyage"
										friendly-name="Voyage" form-name="quotationForm" validation="required" disabled="true"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
							<label class="col-md-5 control-label"> Start Port </label>
							<div class="col-md-7">
								<selectivity list="polList" property="quotation.pol" id="polId"
									ng-model="quotation.pol" name="polId" friendly-name="pol"
									form-name="quotationForm" disabled="true"></selectivity>
							</div>
						</div>
						
						<div class="form-group" ng-if="quotation.option === '3'">
					            <label class="col-md-5 control-label">End Port</label>
					            <div class="col-md-7">
					                <selectivity list="podList" property="quotation.pod" id="podId"
					                    ng-model="quotation.pod" name="podId" friendly-name="End Port"
					                    form-name="quotationForm" disabled="true"></selectivity>
					            </div>
					        </div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label">BAF
									Details</label>
								<div class="col-md-7 ">
									<textarea ng-model="quotation.bafDetails" id="bafDetails"
										rows="2" class="form-control" readonly></textarea>
								</div>
							</div>
						</fieldset>
					</div>

				</div>
				<div class="row book-widget-row">

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">LDN Rate</label>
								<div class="col-md-7">
									<input type="text" class="form-control text-right"
										name="dfRate" id="dfRate" ng-model="quotation.dfRate"
										validation="required" ng-blur="rateChange(quotation.dfRate)" readonly/>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">LDN Volume</label>
								<div class="col-md-7">
									<input type="text" class="form-control text-right"
										name="dfTeus" id="dfTeus" ng-model="quotation.dfTeus"
										friendly-name="DF Teus" validation="required"
										ng-blur="teusChange(quotation.dfTeus)" readonly/>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">

						<div class="form-group">
							<label class="col-md-5 control-label">Weight</label>
							<div class="col-md-7">
								<input type="text" class="form-control text-right"
									name="dfWeight" id="dfWeight" ng-model="quotation.dfWeight"
									friendly-name="DF Weight" readonly/>
							</div>
						</div>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label"> Total value of DF<span
											style="color: red;">*</span>
								</label>
								<div class="col-md-7">
									<input type="text" class="form-control text-right"
										name="dfAmount" id="dfAmount" ng-model="quotation.dfAmount"
										disabled />
								</div>
							</div>
						</fieldset>
					</div>

				</div>

				<div class="row book-widget-row">



					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">MT Rate</label>
								<div class="col-md-7">
									<input type="text" class="form-control text-right"
										name="mtRate" id="mtRate" ng-model="quotation.mtRate" readonly/>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">MT Volume</label>
								<div class="col-md-7">
									<input type="text" class="form-control text-right"
										name="mtTeus" id="mtTeus" ng-model="quotation.mtTeus"
										friendly-name="MT Teus" readonly/>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">

						<div class="form-group" ng-if="quotation.type=='2'">
							<label class="col-md-5 control-label"> Payer<span
											style="color: red;">*</span> </label>
							<div class="col-md-7">
								<selectivity list="payerList" property="quotation.payerCode"
									id="payerCode" ng-model="quotation.payerCode" name="payerCode"
									friendly-name="Payer" form-name="quotationForm" validation="required" disabled="true"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">

						<div class="form-group">
							<label class="col-md-5 control-label"> Currency<span
											style="color: red;">*</span> </label>
							<div class="col-md-7">
								<selectivity list="currencyList"
											property="quotation.currency" id="currency_id"
											ng-model="quotation.currency" name="currency"
											validation="required" friendly-name="Currency"
											form-name="quotationForm" disabled="true"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3" style="margin-left: 25%;padding-left: 5%;">

						<label class="col-md-2 control-label"> </label>
						<div class="col-md-7">
							<div class="input-group">
								<label class="i-checks m-b-none"> <input type="checkbox"
									ng-model="quotation.autoInvoice" disabled="true">
									<i></i>
								</label> <label class="control-label">To Be Automated? </label>
							</div>
						</div>
					</div>

				</div>

				<div class="row book-widget-row">

					<div class="col-sm-12 col-md-3 col-lg-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Sailing Date<span
								style="color: red;">*</span></label>
							<div class="col-md-7">
								<div class='input-group date datetimepick'>
									<ng-bs3-datepicker data-ng-model="quotation.sailingDate"
										id="sailingDate" name="sailingDate"
										friendly-name="Sailing date" validation="required" disabled/>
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
												title="Add File">Upload</button>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>


					<div class="col-sm-12 col-md-3 col-lg-3">
						<div class=""
							ng-repeat="(tIndex, filelist) in quotation.files">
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
					</div>
					
					<div class="col-sm-12 col-md-3 col-lg-3" style="padding-left: 5%;">

						<label class="col-md-2 control-label"> </label>
						<div class="col-md-7">
							<div class="input-group">
								<label class="i-checks m-b-none"> <input type="checkbox" ng-model="quotation.splQuote" value="Y" checked="checked" disabled="true">
								<i style="border-style: outset;border-color: aqua;"></i>
								</label> <label class="control-label">Is Special Quote </label>
							</div>
						</div>
						
					</div>
					
				</div>


				<div class="">
					<table class="table table-striped b-t b-light">
						<tr>
							<th colspan=1 class="width_1 text-center"></th>
							<th colspan=1 class="width_13 text-center">SERVICE<span
											style="color: red;">*</span></th>
							<th colspan=1 class="width_10 text-center" ng-if="quotation.option != '3'">POL</th>
							<th colspan=1 class=" width_10 text-center" ng-if="quotation.option != '3'">POD</th>
							<th colspan=1 class="width_10 text-center" ng-if="quotation.option == '3'">POL<span
											style="color: red;">*</span></th>
							<th colspan=1 class=" width_10 text-center" ng-if="quotation.option == '3'">POD<span
											style="color: red;">*</span></th>
							<!-- <th colspan=1 class=" width_10 text-center">EXCESS VOL.</th> -->
							<th colspan=1 class="width_10 text-center">VALID FROM<span
											style="color: red;">*</span></th>
							<th colspan=1 class="width_10 text-center">VALID TILL<span
											style="color: red;">*</span></th>
							<th colspan=1 class="width_10 text-center">Remarks</th>
							<th colspan=1 class="width_1"></th>
						</tr>
						<tbody ng-repeat="(trIndex, row) in quotation.chargesDetails"
							ng-controller="deadFreightQuotTblCtrl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}">
										<i></i>
								</label></td>
								<!-- <td><selectivity list="sectorListNew" property="row.sector"
										id="sector{{trIndex}}" ng-model="row.sector"
										validation="required" name="sector{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Sector)'}}"
										form-name="quotationForm"></selectivity></td> -->
										<td><input type="text" class="form-control text-left"
									name="sectorName{{trIndex}}" id="sectorName{{trIndex}}"
									ng-model="row.sectorName" disabled="true"/></td>
								<td ng-if="quotation.option != '3'"><selectivity list="row.portList" property="row.pol"
										id="pol{{trIndex}}" ng-model="row.pol" validation="required"
										name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pol)'}}"
										form-name="quotationForm" disabled="true"></selectivity></td>
								<td ng-if="quotation.option != '3'"><selectivity list="row.portList" property="row.pod"
										id="pod{{trIndex}}" ng-model="row.pol" validation="required"
										name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pod)'}}"
										form-name="quotationForm" disabled="true"></selectivity></td>
										
								<td ng-if="quotation.option == '3'"><selectivity list="row.portList" property="row.pol"
										id="pol{{trIndex}}" ng-model="row.pol" validation="required"
										name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pol)'}}"
										form-name="quotationForm" disabled="true"></selectivity></td>
								<td ng-if="quotation.option == '3'"><selectivity list="row.portList" property="row.pod"
										id="pod{{trIndex}}" ng-model="row.pol" validation="required"
										name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pod)'}}"
										form-name="quotationForm" disabled="true"></selectivity></td>

								<!-- <td><input type="text" class="form-control text-right"
									name="exvol{{trIndex}}" id="exvol{{trIndex}}"
									ng-model="row.exvol" /></td> -->

								<td>
									<div class="input-group input-append date"
										id="subValidfromDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											name="subValidfrom" id="subValidfrom{{trIndex}}"
											ng-model="row.subValidfroms" validation="required" friendly-name="{{ 'Row' + ($index+1) + '(Vaild from)'}}" placeholder='dd/mm/yyyy' disabled="true"/> <span
											class="input-group-addon add-on" > <span
											class="glyphicon glyphicon-calendar" ></span>
										</span>
									</div>
								</td>
								<td>
									<div class="input-group input-append date"
										id="subValidToDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											name="subValidTo" id="subValidTo{{trIndex}}"
											ng-model="row.subValidTos" validation="required" friendly-name="{{ 'Row' + ($index+1) + '(Vaild till)'}}" placeholder='dd/mm/yyyy' disabled="true"/> <span
											class="input-group-addon add-on" > <span
											class="glyphicon glyphicon-calendar" ></span>
										</span>
									</div>
								</td>
								<td><textarea ng-model="row.premarks"
										id="premarks{{trIndex}}" name="premarks{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + 'premarks'}}" rows="2"
										form-name="quotationForm"></textarea></td>
								<td>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td>
								<td class=" width_1">
									<button ng-click="copyQuot(trIndex,row)" ng-if="trIndex!=0"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Copy" ng-disabled="row.disabled">
										<i class="fa fa-copyright"></i>
									</button>
								</td>
							</tr>
							<tr>
								<th colspan=1 class="width_1 text-center"></th>
								<th colspan=1 class="width_10 text-center">DF RATE/TEU</th>
								
							</tr>
							<tr>
								<td><label class="i-checks m-b-none"> </label></td>
								<td><input type="text" class="form-control text-right"
									name="dftues{{trIndex}}" id="dftues{{trIndex}}" 
									friendly-name="{{ 'Row' + ($index+1) + '(DF TUESs'}}"
									ng-blur="dfrateChange(quotation.dftues)"
									ng-model="row.dftues" disabled="true"/></td>

								
								
							</tr>
							<tr>
								<td colspan="9">
									<div id="handsondiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"
												id="handsonweight{{trIndex}}" class="handsontable"></div>
										</div>
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handsonweight{{trIndex}}" class="handsontable"></div>
										</div>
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
												<i class="fa fa-save"></i>Save as Draft
											</button>
										</security:authorize>
										<security:authorize access="hasRole('${form_code}_${correction_approve}')">
										<button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="save()">
											<i class="fa fa-save"></i> Save
										</button>
										</security:authorize>
										<button class="btn btn-success" type="button" ng-if="quotation.isDraft=='N'"
											ng-click="saveAs()">
											<i class="fa fa-save"></i> Save As
										</button>
										<button class="btn btn-success" type="button" ng-if="edit"
											ng-click="update()">
											<i class="fa fa-save"></i> Update
										</button>
										<security:authorize access="hasRole('${form_code}_${approve}')">
										<button class="btn btn-success" type="button" ng-if="quotation.isDraft=='Y'"
											ng-click="updateAppr()">
											<i class="fa fa-save"></i> Approve
										</button>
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