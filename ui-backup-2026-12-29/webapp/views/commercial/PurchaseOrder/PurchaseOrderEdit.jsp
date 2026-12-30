<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form"
		style="border: 0px solid Red">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body" style="border: 0px solid Red">
			<form class="form-horizontal" name="purchaseOrderForm" role="form"
				novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"> Purchase Order No. </label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="purchaseOrderNo" ng-model="purchaseOrder.purchaseOrderNo" readonly> 
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label"> Voyage </label>
									<div class="col-md-7 inputGroupContainer">
										<!--	<input type="text" class="form-control input-sm" id="voyage" ng-model="purchaseOrder.voyage" readonly>  -->
										<selectivity list="voyageList" property="purchaseOrder.voyage" id="voyage" disabled="true"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label"> Supplier Name </label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="supplierName" ng-model="purchaseOrder.supplierName" readonly> 
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label"> Physical Supplier </label>
									<div class="col-md-7 inputGroupContainer">
										<!-- <input type="text" class="form-control input-sm" id="supplierName" ng-model="purchaseOrder.supplierName" readonly> -->
										<div class="input-group">
											<!-- <selectivity list="physicalSupplierList" property="purchaseOrder.physicalSupplier" id="txtPhysicalSupplier"></selectivity> -->										
											<!-- <input type="text" class="form-control input-sm" id="txtPhysicalSupplier" ng-model="purchaseOrder.physicalSupplier" ng-keyup="physicalSuppAutoComplete()" /> -->
											
											<input type="text" class="form-control input-sm" id="txtPhysicalSupplier" name="Physical Supplier"  
											ng-model="purchaseOrder.physicalSupplier"  	ng-if="!accountHeadData.edit"												
												typeahead="ac.id as ac.text for ac in physicalSupplierList| filter:$viewValue |limitTo:10"  
												typeahead-min-length='1' typeahead-input-formatter="fetchSelectedPhysicalSupplier($model,purchaseOrder)" />	
											
								          	<span class="input-group-addon add-on input-sm" ng-click="addPhysicalSupplier(purchaseOrder.physicalSupplier)" >
								           		<span class="fa fa-plus"></span>
								          	</span>
								        </div> 
										
									</div>
								</div>
								
										<div class="form-group">
							<label class="col-md-4 control-label"> Credit Terms <span class="red">*</span>
							</label>
							<div class="col-md-5" style="padding-left: 48px;">
								  <select class="form-control input-sm"
										ng-model="purchaseOrder.dueDays"
										ng-options="yr.id as yr.text for yr in sDays"
										name="dueDays" friendly-name="Due Days"
										validation="required">
										<option value="">Select</option>
									</select> 
							</div>(Days)
							 
						</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"> Vessel </label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="vessel" ng-model="purchaseOrder.vessel" readonly> 
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label"> Port Of Supply </label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="port" ng-model="purchaseOrder.port" readonly> 
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label"> Telephone No. </label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="telephoneNo" ng-model="purchaseOrder.telephoneNo" readonly> 
									</div>
								</div>
								
									<div class="form-group">
									<label class="col-md-5 control-label"> BC No. </label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="bunkerConf" ng-model="purchaseOrder.bunkerConf" readonly> 
									</div>
								</div>
								
						<!-- 	<div class="form-group">
									<label class="col-md-5 control-label"> Attachment </label>
									<div class="col-md-4 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="uploadText" ng-model="BunkerRateData.attachment"> 
									</div>
									<div class="col-md-2">
										<button class="btn btn-success" ng-click="fileUploadBunker()">upload</button>
									</div>
								</div>  -->
								
								<div class="form-group">
												<label class="col-md-5 control-label">File Upload </label>
												<div class="col-md-7">
													<div class="input-group">
														<input id="fileUpload" type="file"
															class="form-control btn-primary" name="excelfile"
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
										
										<div class="col-sm-12 col-md-6 col-lg-6">
	<div class="" ng-repeat="(tIndex, filelist) in purchaseOrder.uploadfiles">
		<a id="tbnewExport{{tIndex}}" style="display: none"
			href="{{filelist.filepath}}/{{filelist.filename}}"
			download="{{filelist.filename}}"></a>
			
		<!-- Existing Files (Already saved in backend) -->
		<div ng-if="filelist.filepath && filelist.filepath != ''">
			{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color: green; cursor:pointer;">{{filelist.filename}}</a>
			
			<!-- Delete button will show only if PO is NOT verified -->
			<button class="btn btn-default input-sm" type="button"
				ng-click="deleteuploadfiles(filelist.filename)"
				data-toggle="tooltip" title="Delete file"
				ng-if="purchaseOrder.verifyFlag != 'Y'">
				<i class="fa fa-trash"></i>
			</button>
		</div>

		<!-- New Files (Just added now, not yet saved) -->
		<div ng-if="!filelist.filepath || filelist.filepath == ''">
			{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
			<button class="btn btn-default input-sm" type="button"
				ng-click="deleteuploadfiles(filelist.filename)"
				data-toggle="tooltip" title="Delete file">
				<i class="fa fa-trash"></i>
			</button>
		</div>
	</div>
</div>
								
								
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-5 control-label"> Contact Person </label>
								<div class="col-md-7 inputGroupContainer">
									<input type="text" class="form-control input-sm" id="contactPerson" ng-model="purchaseOrder.contactPerson" readonly> 
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label"> Fax No. </label>
								<div class="col-md-7 inputGroupContainer">
									<input type="text" class="form-control input-sm" id="faxNo" ng-model="purchaseOrder.faxNo" readonly> 
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-5 control-label"> Address </label>
								<div class="col-md-7 inputGroupContainer">
									<textarea class="form-control input-sm" rows="3" id="address" 
									ng-model="purchaseOrder.address" style="resize:none" readonly></textarea> 
								</div>
							</div>
						</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10">
						<div class="table-responsive">
							<table class="table table-striped b-t b-light">
								<thead>
									<tr>
										<th colspan=1 class="width_1"></th>
										<th colspan=1 class="width_15 text-center">Type of Fuel</th>
										<th colspan=1 class="width_10 text-center">Qty Req(Mt)</th>
										<!-- <th colspan=1 class="width_05 text-center">Grade</th> -->								
										<th colspan=1 class="width_10 text-center">Amount/unit</th>
										<th colspan=1 class="width_10 text-center">Nominated Qty (Mt)</th>
										<th colspan=1 class="width_10 text-center">Delivered Qty (Mt)</th>
										<th colspan=1 class="width_10 text-center">Platts Bunkerwire</th>
										<th colspan=1 class="width_10 text-center">BW Platts - Port</th>
										<th colspan=1 class="width_15 text-center">Amount</th>
									</tr>
								</thead>								
								<tbody ng-repeat="(trIndex, row) in purchaseOrder.purchaseTable">
									<tr>
										<td>
											<label class="i-checks m-b-none"> 
											<input type="checkbox" ng-model="row.section" id="section{{$index}}"><i></i>
											</label>										
										</td>
										<td>
											<span ng-if="row.tableAdd == 'Y'">
												<select class="form-control input-sm" data-ng-model="row.typeOfFuel" ng-options="f for f in fuelType" id="typeOfFuel{{trIndex}}" ng-change="setbunkerid(row)" friendly-name="{{ 'row' + $index + 'typeOfFuel)'}}"></select>
												
											</span>
											<span ng-if="row.tableAdd != 'Y'">
												<input class="form-control input-sm" type="text" ng-model="row.typeOfFuel" name="typeOfFuel{{$index}}" disabled>
											</span>
										</td>
										
										<!-- removed fields based on Jyrell advise-->
										<td ng-if="row.bunkerId!='BT004' && row.bunkerId!='BT013' && row.bunkerId!='BT015'" style="background-color: #f17d7d80;"><input class="form-control input-sm" type="text" ng-model="row.qtyReq"
											name="qtyReq{{$index}}" disabled>
										</td>
										<td ng-if="row.bunkerId=='BT004' || row.bunkerId=='BT013' || row.bunkerId=='BT015'">
										</td>
										<!-- removed fields based on Jyrell advise-->
										
										<!-- <td><input class="form-control input-sm" type="text"
											ng-model="row.grade" id="grade{{$index}}" disabled>
										</td> -->
										<td>
											<span ng-if="row.tableAdd == 'Y'">
												<input class="form-control input-sm" type="text" ng-model="row.amountUnit" id="amountUnit{{$index}}" ng-keyup="calculateTotalAmt(row,row.qtySupplied,$index,row)">
											</span>
											<span ng-if="row.tableAdd != 'Y' && row.bunkerId!='BT004' && row.bunkerId!='BT015'">
												<input class="form-control input-sm" type="text" ng-value="row.amountUnit | number:2" id="amountUnit{{$index}}" disabled>
											</span>
											<span ng-if="row.tableAdd != 'Y' && (row.bunkerId=='BT004' || row.bunkerId=='BT015')">
												<input class="form-control input-sm" type="text" ng-model="row.amountUnit" id="amountUnit{{$index}}" ng-keyup="calculateQty(row.qtySupplied,$index,row)">
											</span>
										</td>
										
										<!-- removed fields based on Jyrell advise-->
										<td ng-if="row.bunkerId!='BT004' && row.bunkerId!='BT013' && row.bunkerId!='BT015'"><input class="form-control input-sm" type="text"
											ng-model="row.qtyNominated" id="qtyNominated{{$index}}" disabled>
										</td>
										<td ng-if="row.bunkerId=='BT004' || row.bunkerId=='BT013' || row.bunkerId=='BT015'">
										</td>
										<!-- removed fields based on Jyrell advise-->	
																			
										<td ng-if="row.bunkerId=='BT001' || row.bunkerId=='BT011' || row.bunkerId=='BT012' || row.bunkerId=='BT009' || row.bunkerId=='BT019'" style="background-color: #27c24c80;"><input class="form-control input-sm" type="text" ng-model="row.qtySupplied" ng-keyup="calculateQty(row.qtySupplied,$index,row)"  ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" ng-disabled=" (purchaseOrder.eStatus) ?  true : false"></td>
										<td ng-if="row.bunkerId=='BT002' || row.bunkerId=='BT010'" style="background-color: #27c24c80;"><input class="form-control input-sm" type="text" ng-model="row.qtySupplied" ng-keyup="calculateQty(row.qtySupplied,$index,row)" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" ng-disabled=" (purchaseOrder.eStatus) ?  true : false"></td>
										<td ng-if="row.bunkerId=='BT005' || row.bunkerId=='BT006'" style="background-color: #27c24c80;"><input class="form-control input-sm" type="text" ng-model="row.qtySupplied" disabled></td>
										<td ng-if="row.bunkerId=='BT004' || row.bunkerId=='BT013' || row.bunkerId=='BT015'"></td>
										<td ng-if="row.bunkerId==''" style="background-color: #27c24c80;"><input class="form-control input-sm" type="text" ng-model="row.qtySupplied" disabled></td>	
																
										<td ng-if="row.bunkerId=='BT001' || row.bunkerId=='BT011' || row.bunkerId=='BT012' || row.bunkerId=='BT009' || row.bunkerId=='BT019'"><input class="form-control input-sm" type="text" ng-model="row.marketRateDtl" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" ng-disabled=" (purchaseOrder.eStatus) ?  true : false"></td>
										<td ng-if="row.bunkerId=='BT002' || row.bunkerId=='BT010'"><input class="form-control input-sm" type="text" ng-model="row.marketRateDtl" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" ng-disabled=" (purchaseOrder.eStatus) ?  true : false"></td>
										<td ng-if="row.bunkerId=='BT005' || row.bunkerId=='BT006'"><input class="form-control input-sm" type="text" ng-model="row.marketRateDtl" disabled></td>
										<td ng-if="row.bunkerId=='BT004' || row.bunkerId=='BT013' || row.bunkerId=='BT015'"></td>
										<td ng-if="row.bunkerId==''"><input class="form-control input-sm" type="text" ng-model="row.marketRateDtl" disabled></td>

										<td ng-if="row.bunkerId=='BT001' || row.bunkerId=='BT011' || row.bunkerId=='BT012' || row.bunkerId=='BT009' || row.bunkerId=='BT019'"><span> <selectivity list="portList" property="row.bwPlattsPort" name="row.bwPlattsPort"></selectivity></span></td>
										<td ng-if="row.bunkerId=='BT002' || row.bunkerId=='BT010'"><span> <selectivity list="portList" property="row.bwPlattsPort" name="row.bwPlattsPort"></selectivity></span></td>
										<td ng-if="row.bunkerId=='BT005' || row.bunkerId=='BT006'"><input class="form-control input-sm" type="text" ng-model="row.bwPlattsPort" disabled></td>
										<td ng-if="row.bunkerId=='BT004' || row.bunkerId=='BT013' || row.bunkerId=='BT015'"></td>
										<td ng-if="row.bunkerId==''"><input class="form-control input-sm" type="text" ng-model="row.bwPlattsPort" disabled></td>
										
										<td><input class="form-control input-sm" type="text"
											ng-value="row.amount | number:2" id="amount{{$index}}" name="amount{{$index}}" disabled>
										</td>
									</tr>									
								</tbody>		
							</table>
							
							<div class="col-md-4">
					        <button ng-click="addRow(purchaseOrder.purchaseTable)" class="btn btn-sm btn-info" tooltip="Add Row" type="button">
					         <i class="fa fa-plus"></i>
					        </button>
					        <button ng-click="removeRow(purchaseOrder.purchaseTable)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
					         <i class="fa  fa-trash-o"></i>
					        </button>
					       </div>
					       
						</div> <!-- /table-responsive -->
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="form-group">
							<div class="col-md-2">
								<!-- <input type="text" class="form-control input-sm"
									id="quantity" name="quantity"
									ng-model="purchaseOrder.totalBunkerQty" readonly> -->
							</div>
							<label class="col-md-2 col-md-offset-6 text-right control-label">Total</label>
							<div class="col-md-2">
								<input type="text" class="form-control input-sm"
									id="totalAmount" name="totalAmount"
									ng-value="purchaseOrder.totalBunkerValue | number:2" readonly>
							</div>
						</div> 
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-6 control-label"> Supplied  Date </label>
									<div class="col-md-5 inputGroupContainer">
										<div class="input-group date datetimepick" id="supDate">
								          <input type="text" class="form-control input-sm" name="Supplier Date" id="supplierDate" 
								          ng-model="purchaseOrder.supplierDate" placeholder='dd/mm/yyyy'/>
								          <span class="input-group-addon add-on">
								           <span class="glyphicon glyphicon-calendar"></span>
								          </span>
								        </div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-3 control-label"> Invoice No </label>
									<div class="col-md-5 inputGroupContainer">
										<textarea class="form-control input-sm" rows="1" style="resize:none" id="remarks" ng-model="purchaseOrder.remarks"></textarea> 
									</div>
								</div>
							</fieldset>
						</div>	
					</div>
					
					<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-6 control-label"> Nomination Date </label>
									<div class="col-md-5 inputGroupContainer">
										<div class="input-group date nominateddatetimepick" id="NomDate">
								          <input type="text" class="form-control input-sm" name="nominationDate" id="nominationDate" 
								          ng-model="purchaseOrder.nominationDate" placeholder='dd/mm/yyyy'/>
								          <span class="input-group-addon add-on">
								           <span class="glyphicon glyphicon-calendar"></span>
								          </span>
								        </div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-3 control-label"> BDN No. </label>
									<div class="col-md-5 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="bndNo" ng-model="purchaseOrder.bndNo"/>  
									</div>
								</div>
							</fieldset>
						</div>	
					</div>
					
					<!-- <div class="col-sm-12 col-md-12 col-lg-12 padding-top-10">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-6 control-label">Platts Bunkerwire</label>
									<div class="col-md-5 inputGroupContainer">
										<input type="text" class="form-control input-sm"    id="marketRate"   ng-model="purchaseOrder.marketRate"/>  
									</div>
								</div>
							</fieldset>
						</div>	

						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-3 control-label">BW Platts - Port</label>
									<div class="col-md-5 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="portSubField"   ng-model="purchaseOrder.portSubField"/>  
									</div>
								</div>
							</fieldset>
						</div>	
					</div> -->
					
					<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10">
						<div class="col-sm-6 col-md-6 col-lg-6">
						</div>	
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-3 control-label"> Credit Note No </label>
									<div class="col-md-5 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="creditNo"   ng-model="purchaseOrder.creditNo"/>  
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</div> <!-- /row -->
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success"
								ng-click="update(purchaseOrderForm,purchaseOrder)">
								<i class="fa fa-save"></i> Update
							</button>
							
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							
							<button class="btn btn-danger" ng-click="cancel()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<script type="text/ng-template" id="fileModal">
	<div class="modal-header"> File Upload</div>
		<div class="row">
			<div class="col-lg-12">
				<div class="col-lg-12">
					<input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadBunkerRateFile(this)"/>
				</div>
			</div> 
		</div>
		<div class="modal-footer">
			<button class="btn btn-info" type="button" ng-click="uploadBunkerRate()">OK</button>
			<button class="btn btn-danger" ng-click="closeBunkerRateDialog()">Cancel</button>
		</div>
 </script>
