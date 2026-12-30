<style>
.custom-col-md-6 {
	padding-right: 0px;
	padding-left: 0px;
}

.custom-col-md-3 {
	padding-right: 25px;
}

.tooltip {
	background-color: #000;
	border: 1px solid #fff;
	padding: 10px 15px;
	width: 200px;
	display: none;
	color: #fff;
	text-align: left;
	font-size: 12px;
	/* outline radius for mozilla/firefox only */
	-moz-box-shadow: 0 0 10px #000;
	-webkit-box-shadow: 0 0 10px #000;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="generalInvoiceDFForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Company</label>
									<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
											name="Company" ng-model="dfGenInv.companyName"
											id="Company" friendly-name="Company" disabled="true"/>
									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5">Invoice
										Date
									</label>
									<div class="col-md-7">
										<ng-bs3-datepicker data-ng-model="dfGenInv.invDate"
											id="InvoiceDate" name="InvoiceDate"
											form-name="generalInvoiceForm" friendly-name="Invoice Date" />
									</div>
								</div>
							</div>

								<div class="col-md-4 pull-right"> 
								<div class="form-group">
									<label class="col-md-5 control-label">DF Related</label> <label
										class="col-md-1 control-label"> <input type="checkbox"
										name="dfRelated" id="dfRelated"
										ng-model="dfGenInv.dfRelated" disabled="true">
									</label>
								</div>
								</div>					 
						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Vessel </label>
									<div class="col-md-7">
	                                    <input type="text" class="form-control input-sm text-right"
											name="VesselName" ng-model="dfGenInv.vesselName"
											id="VesselName" friendly-name="VesselName" disabled="true"/>
									</div>
								</div>
							</div>
							<div class="col-md-4"  >
								<div class="form-group">
									<label class="col-md-5 control-label">Voyage</label>
									<div class="col-md-7"> 
									 <input type="text" class="form-control input-sm text-right"
											name="Voyage" ng-model="dfGenInv.voyage"
											id="Voyage" friendly-name="Voyage" disabled="true"/>
									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">POL</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="pol" ng-model="dfGenInv.pol"
											id="pol" friendly-name="pol" disabled="true"/>
									</div>
								</div>
							</div>


						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Customer</label>
									<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
											name="customer" ng-model="dfGenInv.customerName"
											id="customer" friendly-name="customer" disabled="true"/>
									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Payer </label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="payer" ng-model="dfGenInv.payerName"
											id="payer" friendly-name="payer" disabled="true"/>
									</div>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Currency<span
										style="color: red;">*</span></label>
									<div class="col-md-7" >
                                           <input type="text" class="form-control input-sm text-right"
											name="currency" ng-model="dfGenInv.currency"
											id="currency" friendly-name="currency" disabled="true"/>
									</div>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Exchange Rate</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="exRate" ng-model="dfGenInv.exRate"
											id="exRate" friendly-name="exRate" disabled="true"/>
									</div>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Subject</label>
									<div class="col-md-7">
										  <textarea id="txtNarration" ng-model="dfGenInv.subject" name="Narration" friendly-name="Narration" 
			        class="custom-scroll width_100" rows="2"></textarea>
									</div>
								</div>
							</div>

						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>
 
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Units</label>
									<div class="col-md-7">
										<div class="row">
											<div class="col-md-6 custom-col-md-6 pull-left ">
												<label class="col-md-3 custom-col-md-3 control-label">20'</label>
												<input type="text" class="col-md-5 input-sm" id="unit20"
													ng-model="dfGenInv.unit20"/>
											</div>
											<div class="col-md-6 custom-col-md-6 pull-left">
												<label class="col-md-3 custom-col-md-3 control-label">40'</label>
												<input type="text" class="col-md-5 input-sm" id="unit40"
													ng-model="dfGenInv.unit40"/>
											</div>
										</div>
									</div>
								</div>
							</div>



							<div class="col-md-4" ng-if="generalinvoice.CompanyCode !='C0029'">
								<div class="form-group">
									<label class="col-md-5 control-label">POD</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="pod" ng-model="dfGenInv.pod"
											id="pod" friendly-name="pod" disabled="true"/>
									</div>
								</div>
								
								
							</div>

							<div class="col-md-4">
								<div class="form-group"  >
									<label class="col-md-5 control-label">Service</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="service" ng-model="dfGenInv.service"
											id="service" friendly-name="service" disabled="true"/>
									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Quotation</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="quotNo" ng-model="dfGenInv.quotNo"
											id="quotNo" friendly-name="quotNo" disabled="true"/>
									</div>
								</div>
							</div>
 							
					<div class="col-sm-12 col-md-4 col-lg-4">
					
					       <div class="form-group" >							
							<label class="col-md-5 control-label">File Upload</label>
								<div class="col-md-7">
								<div class="input-group">
								  <input type="file" class="form-control btn-primary" name="excelfile" 
								  ng-model="excelfile"
								  onchange="angular.element(this).scope().uploadFile(this)" />
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button" ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<div class="" ng-repeat="(tIndex, filelist) in dfGenInv.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.invoiceno!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											</div>
											
											<div ng-if="filelist.invoiceno==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div>
							
							</div>
					</div>
					 
					 
						</fieldset>
					</div>
							<div class="col-sm-12">
						<fieldset>
							
							
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">WO</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm" id="workOrder"
											ng-model="dfGenInv.wororder" name="workOrder" disabled="true">
									</div>
								</div>
							</div>

						</fieldset>
					</div>
				</div>


				<div class="table-responsive">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1"></th>
								<!-- <th colspan=1 class="width_13 text-center">Sub Group</th> -->
								<th colspan=1 class="width_2 text-center visible-left">Sl
									No</th>
								<th colspan=1 class="width_13 text-center">Account Head<span
									style="color: red;">*</span></th>
								<th colspan=1 class="width_13 text-center">Sub Accout Code</th>
								<th colspan=1 class="width_13 text-center">Narration<span
									style="color: red;">*</span></th>
								<th colspan=1 class="width_10 text-center">TC Amount<span
									style="color: red;">*</span></th>
								<th colspan=1 class=" width_10 text-center">BC
									Amount(USD)<span style="color: red;">*</span>
								</th>
							</tr>
						</thead>

						<tbody ng-repeat="(trIndex, row) in dfGenInv.GIDtl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{$index}}"><i></i></label></td>
								<td class="visible-left"><label ng-model="row.slNo"
									id="slNo{{$index}}" ng-bind="row.slNo"></label>
								</td>
								<td>
								           <input type="text" class="form-control input-sm text-right"
											name="{{ 'Account Head Name' + $index }}" ng-model="row.accountheadName"
											id="accountHeadName{{$index}}" friendly-name="{{ 'Row' + $index + '(Account Head Name)'}}" disabled="true"/>
								</td>
								<td>
										   <input type="text" class="form-control input-sm text-right"
											name="{{ 'Sub Account' + $index }}" ng-model="row.subaccount"
											id="subAccount{{$index}}" friendly-name="{{ 'Row' + $index + '(sub Account)'}}" disabled="true"/>
									
								</td>
								<td>
								           <input class="form-control input-sm" type="text" ng-model="row.narration" id="narration{{$index}}"
									       name="narration{{$index}}" validation="required" friendly-name="{{ 'Row' + $index + '(Narration)'}}" >
							    </td>
                                <td>
                                           <input class="form-control input-sm text-right" type="text" ng-model="row.tcAmount" id="TCamount{{$index}}"
									       step="0.01" ng-keyup="calculateTCtoBCAmount(row.tcAmount,row)" name="TCamount{{$index}}"
									       validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
									       step="0.01" friendly-name="{{ 'Row' + $index + '(TCamount)'}}" disabled="true">
								</td>
								<td>
								          <input class="form-control input-sm text-right" type="text" ng-model="row.bcAmount" id="BCamount{{$index}}"
									      step="0.01" ng-keyup="calculateBCtoTCAmount(row.bcAmount,row)" name="BCamount{{$index}}"
									      validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
									      step="0.01" friendly-name="{{ 'Row' + $index + '(BCamount)'}}">
								</td>
							</tr>



							<tr ng-if="dfGenInv.company !='C0029'">
								<td colspan="12">
									<div class="col-sm-12">
										<div class="col-sm-2 padding-top-5" >
											<label class="col-md-4 control-label"> Voyage </label>
											<div class="col-md-8">
												 <input class="form-control input-sm" type="text" ng-model="row.voyagecode" id="voyagecode{{trIndex}}"  name="voyagecode{{trIndex}}" disabled="true">
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" >
											<label class="col-md-5 control-label"> Vessel </label>
											<div class="col-md-7">
												 <input class="form-control input-sm" type="text" ng-model="row.vesselcode" id="vesselcode{{trIndex}}"  name="vesselcode{{trIndex}}" disabled="true">
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" >
											<label class="col-md-5 control-label"> Service </label>
											<div class="col-md-7">
												<input class="form-control input-sm" type="text" ng-model="row.sectorcode" id="sectorcode{{trIndex}}"  name="sectorcode{{trIndex}}" disabled="true">
											</div>
										</div>
										</div>
								</td>
							</tr>
						</tbody>

					</table>

					<div class="padding-right-5">
						<div class="col-md-8">
							<div class="form-group">
								<label class="col-md-6 control-label">Total</label>
								<div class="col-md-3">
									<input type="text" class="form-control input-sm text-right"
										id="TxtTotalTcAmt" name="totalTcAmt"
										ng-model="dfGenInv.TotalTCamount" readonly>
								</div>
								<div class="col-md-3">
									<input type="text" class="form-control input-sm text-right"
										id="TxtTotalBcAmt" name="totalBcAmt"
										ng-model="dfGenInv.TotalBCamount" readonly>
								</div>
							</div>
						</div>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button"
								ng-if="!generalinvoice.isEdit"
								ng-click="onSubmitDraft(dfGenInv)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-danger" ng-click="cancel()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
				<!-- sub table Ends -->
			</form>
		</div>
	</div>
</div>
