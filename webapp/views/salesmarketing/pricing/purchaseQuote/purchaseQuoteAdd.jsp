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
							<div class="form-group " ng-if="edit">
								<label class="col-md-5 control-label"><b>Quotation
										No</b></label>
								<div class="col-md-7">
									<label class="col-md-12 text-left">{{quotationEdit}}</label>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">Vendor</label>
								<div class="col-md-7">
									<selectivity list="vendorList" property="quotation.vendor"
										id="vendor_id" ng-model="quotation.vendor" name="vendor_id"
										validation="required" friendly-name="Vendor"
										form-name="quotationForm" disabled="disabled"
										nextvalue="currency" validation="required"></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">Date of Issue</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date"
										id="dataOfIssuesDate">
										<input type="text" class="form-control input-sm"
											name="dataOfIssues" id="dataOfIssues"
											ng-model="quotation.dataOfIssues" placeholder='dd/mm/yyyy'
											friendly-name="Date of Issue" validation="required"
											ng-disabled="disabled" nextvalue="quotationType_id" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">

									<selectivity list="vesselList" property="quotation.vessel"
										id="Vessel_id" ng-model="quotation.vessel" name="vessel_id"
										friendly-name="Vessel" form-name="quotationForm"
										disabled="disabled"></selectivity>


								</div>

							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Currency</label>
								<div class="col-md-7">
								
										<selectivity list="currencyList" property="quotation.currency"
										id="currency_id" ng-model="quotation.currencyid" name="currency_id"
										 friendly-name="Currency"
										form-name="quotationForm" disabled="disabled"
										nextvalue="exchangeRate"></selectivity>
																				
								</div>
							</div>
							<div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label">Quotation
									Type</label>
								<div class="col-md-7">

									<selectivity list="quotationTypeList"
										property="quotation.quotationType" id="quotationType_id"
										name="quotationType_id" ng-model="quotation.quotationType"
										object="quotationType" friendly-name="Quotation Type"
										validation="required" form-name="quotationForm"
										disabled="disabled" nextvalue="remarks"></selectivity>



								</div>
							</div>
							<div class="form-group"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">

									<selectivity list="voyageList" property="quotation.voyage"
										id="voyage_id" ng-model="quotation.voyage" name="voyage_id"
										friendly-name="VOYAGE" form-name="quotationForm"
										disabled="disabled"></selectivity>


								</div>

							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Exchange Rate</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										id="exchangeRate" ng-model="quotation.exchangeRate"
										nextvalue="paymentTerms">
								</div>
							</div>
							<div class="form-group">

								<label class="col-md-2 control-label"> </label>
								<div class="col-md-7">
									<div class="input-group">
										<label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="quotation.marsa" ng-click="quotation.indiaPort=quotation.marsa ==true ? null : 'N'"> <i></i>
										</label> <label class="control-label">MARSALINER </label>
									</div>
								</div>
							</div>
							
         <div class="form-group">
             <label class="col-md-5 control-label" style="margin-top:-1%">India Port<span
									style="color: red;"> *</span></label>
                <div class="col-md-7" style="margin-left:-6%">
                       <div class="radio radio-inline">
                            <label class="i-checks">
                                <input type="radio" ng-disabled ="!quotation.marsa" class="radiobox style-0" checked="checked" name="indiaPort" ng-model="quotation.indiaPort" value="Y" checked="checked" validation="required" friendly-name="India Port">
                                <i></i>
                                 Yes
                           </label>
                       </div>
                 <div class="radio  radio-inline">
                      <label class="i-checks">
                          <input type="radio" ng-disabled ="!quotation.marsa" class="radiobox style-0"  ng-model="quotation.indiaPort" value="N" checked="checked" name="indiaPort" validation="required" friendly-name="India Port">
                          <i></i>
                          No
                     </label>
                </div>
             </div>
        </div>
        
       
							
							<!-- <div class="form-group">

								<label class="col-md-2 control-label"> </label>
								<div class="col-md-7">
									<div class="input-group">
										<label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="quotation.veresk"
											ng-disabled="disabled"> <i></i>
										</label> <label class="control-label">Veresk </label>
									</div>
								</div>
							</div>
							
							<div class="form-group">

								<label class="col-md-2 control-label"> </label>
								<div class="col-md-7">
									<div class="input-group">
										<label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="quotation.prmoc"  id="prmoc"
											ng-disabled="disabled"> <i></i>
										</label> <label class="control-label">PRMOC </label>
									</div>
								</div>
							</div> -->
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Payment Terms</label>
							<div class="col-md-7">
								<div class="row">
									<div class="col-md-4 padding-right-0">
										<input type="text" class="form-control input-sm"
											id="paymentTerms" ng-model="quotation.paymentTerms"
											name="paymentTerms" nextvalue="paymentMode"
											friendly-name="Payment Terms" validation="required"
											ng-disabled="disabled">
									</div>
									<div class="col-md-8 padding-left-0">
										<select class="form-control input-sm" id="paymentMode"
											name="paymentMode" friendly-name="Payment Mode"
											ng-disabled="disabled" ng-model="quotation.paymentMode"
											validation="required" nextvalue="dataOfIssues">
											<option value="Days">Days</option>
											<option value="Week">Week</option>
											<option value="Month">Month</option>
											<option value="Year">Year</option>
										</select>
									</div>
								</div>
							</div>
						</div>
						<div class="form-group">
								<label class="col-md-5 control-label">Container Type</label>
								<div class="col-md-7">
									<div class="input-group">
										<selectivity list="containerTypeList"
											property="quotation.containerType" id="containerType_id"
											ng-model="quotation.containerType" name="containerType_id"
											friendly-name="containerType" form-name="quotationForm"
											disabled="disabled"></selectivity>

										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('ContainerType')"
												style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>
								</div>

							</div>
						<div class="form-group ">
							<label for="inputPassword" class="col-md-5 control-label">Remarks</label>
							<div class="col-md-7 ">
								<textarea ng-model="quotation.remarks" id="remarks" rows="2"
									class="form-control" nextvalue="termsofshipment0"></textarea>
							</div>
						</div>
					</div>
				</div>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-6 col-lg-6">

						<div class="form-group">
							<label class="col-md-3 control-label">File Upload </label>
							<div class="col-md-7">
								<div class="input-group">
									<input type="file" class="form-control btn-primary"
										name="excelfile"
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
					</div>
					
					
					
					
					<div class="col-sm-12 col-md-6 col-lg-6">
						<div class="" ng-repeat="(tIndex, filelist) in quotation.files">
							<a id="tbnewExport{{tIndex}}" style="display: none"
								href="{{filelist.filepath}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a>
							<div ng-if="filelist.quotation!=''">
								{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
									style="color: green">{{filelist.filename}}</a>
							</div>

							<div ng-if="filelist.quotation==''">
								{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
								<button class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfiles(filelist.filename)"
									data-toggle="tooltip" title="Delete File">
									<i class="fa fa-trash"></i>
								</button>
							</div>

						</div>
					</div>
				</div>
				
				
				
				
				
				<div class="" ng-repeat="(tIndex, table) in quotation.charges">
					<table class="table table-striped b-t b-light">
						<tr>
							<th colspan=1 class="width_1 text-center"></th>
							<th colspan=1 class="width_10 text-center">TERMS OF SHIPMENT</th>
							<th colspan=1 class="width_13 text-center">SECTOR</th>
							<th colspan=1 class="width_13 text-center">CUST #</th>
							<!-- <th colspan=1 class="width_13 text-center">ORIGIN</th> -->
							<th colspan=1 class="width_10 text-center">POL</th>
							<th colspan=1 class=" width_10 text-center">POD</th>
							<th colspan=1 class="width_10 text-center">VALID FROM</th>
							<th colspan=1 class="width_10 text-center">VALID TILL</th>
							<th colspan=1 class="width_1"></th>
							<th colspan=1 class="width_1"></th>
						</tr>
						<tbody ng-repeat="(trIndex, row) in table.chargesDetails"
							ng-controller="tableCtrl">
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
												friendly-name="{{ 'Row' + $index + '(Terms Of Shipment )'}}"
												form-name="quotationForm" disabled="row.disabled"></selectivity>


										</div>
									</div>
								</td>
								<td><selectivity list="sectorList" property="row.service"
										id="service{{trIndex}}" ng-model="row.service"
										validation="required" name="service{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(SECTOR)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
								</td>
								<td><selectivity list="customerList"
										property="row.customer" id="customer{{trIndex}}"
										ng-model="row.customer" name="customer{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(CUSTOMER)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
								</td>
								<!-- <td><selectivity list="portListOrigin" property="row.portCode"
										id="portCode{{trIndex}}" ng-model="row.portCode"
										name="portCode{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(PORTCODE)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
								</td> -->
								<td><selectivity list="row.portList" property="row.pol"
										id="pol{{trIndex}}" ng-model="row.pol" validation="required"
										name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(POL)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
								</td>
								<td><selectivity list="row.portList" property="row.pod"
										id="pod{{trIndex}}" ng-model="row.pod" validation="required"
										name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(POD)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
								</td>
								<td>
									<div class="input-group input-append date"
										id="subValidfromDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											 validation="required" friendly-name="{{ 'Row' + ($index+1) + '(From Date)'}}"
											name="subValidfrom" id="subValidfrom{{trIndex}}"
											ng-model="row.subValidfroms" placeholder='dd/mm/yyyy'
											ng-disabled="row.disabled" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</td>
								<td>
									<div class="input-group input-append date"
										id="subValidToDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											name="subValidTo" id="subValidTo{{trIndex}}"
											ng-model="row.subValidTos" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</td>
								<td>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td>
								<td>
									<button ng-click="copyQuot(trIndex,row)" ng-if="trIndex!=0"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Copy" ng-disabled="row.disabled">
										<i class="fa fa-copyright"></i>
									</button>
								</td>
							</tr>
							<tr>
								<td colspan="7">
									<div id="handsondiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</td>
							</tr>
						</tbody>
					</table>
					<button ng-click="addRow(table)" class="btn btn-sm btn-info"
						ng-disabled="subForm.$invalid" type="button">
						<i class="fa fa-plus"></i>
					</button>
					<button ng-click="removeRow(table)" class="btn btn-sm btn-danger"
						ng-disabled="userForm{{$index}}.$invalid" type="button">
						<i class="fa  fa-trash-o"></i>
					</button>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="onSave(quotationForm,quotation)">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" type="button" ng-if="edit"
											ng-click="onUpdate(quotationForm,quotation)">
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
</div>