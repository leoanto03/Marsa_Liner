<style>
#Address {
	height: 80px;
	resize: none;
}
.qc-btn{
color: #ffffff !important;
background-color: #A9C0EE;
border-color: #189ec8;
width: 33px;
height: 28px;
}
</style>


<!-- #MAIN CONTENT -->
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="grnAdd"
				ng-submit="return false">
				<input type="hidden" class="form-control input-sm" data-ng-model="grnData.grnId" >
				<!-- Form field start -->
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class ="col-md-6">
							<div class="form-group" data-ng-if="isEdit">
								<label class="col-md-4 control-label">GRN No</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" ng-model="grnData.grnCode" readonly>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">GRN Date <span class="font-red"> *</span></label>
								<div class="col-md-7">
									<div class='input-group date datetimepick'>
										<div class="dropdown">
											<a class="dropdown-toggle" id="grndate" role="button"
												data-toggle="dropdown" data-target="#" href="#">
												<div class="input-group">
													<input type="text" class="form-control"
														placeholder="dd/mm/yyyy" name="GRN Date"
														data-validator="required" data-valid-method="submit"
														data-message-id="GRN Date"
														data-ng-model="grnData.grnDate"
														style="padding-right: 107px;"><span
														class="input-group-addon"><i
														class="glyphicon glyphicon-calendar"></i></span>
												</div>
											</a>
											<ul class="dropdown-menu" role="menu"
												aria-labelledby="dLabel">
												<datetimepicker
													data-ng-model="grnData.grnDate"
													data-on-set-time="grnData.grnDate = onDateSet(newDate)"
													data-datetimepicker-config="{ dropdownSelector: '#grndate',startView:'day', minView:'day'}" />
											</ul>
										</div>
									</div>
								</div>
							</div>
							<div class="form-group">
		        				<label class="col-md-4 control-label"> Company <span class="font-red"> *</span></label>
		        				<div class="col-md-7">
			        				<selectivity list="companyList" property="grnData.companyId" id="hospital"
			        				ng-model="grnData.companyId" name="hospital" form-name = "grnAdd"
			        				validation="required" friendly-name="Company"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Vendor Name <span class="font-red"> *</span></label>
								<div class="col-md-7">
									<selectivity list="vendorList" property="grnData.vendorId" id="ac.vendorName"></selectivity>
								</div>
							</div>

							<div class="form-group">
					            <label class="col-md-4 control-label"> Vendor Address
					            </label>
					            <div class="col-md-7">
						             <div class="col-md-12 no-padding ">
						             	<textarea class="text-left form-control input-sm" rows="2" cols="15"  style="resize: none" readonly ng-model="purchaseData.address"> </textarea>
						             </div>
						             <div class="col-md-12 no-padding">
							             <div class="col-md-6 no-padding padding-top-5 ">
												<input type="text" class="form-control input-sm" placeholder="city" readonly  ng-model="purchaseData.city">
							             </div>
							             <div class="col-md-6 no-padding padding-top-5 ">
							             	<input type="text" class="form-control input-sm" placeholder="state" ng-model="purchaseData.state" readonly>
							             </div>
							             <div class="col-md-12 no-padding padding-top-5 ">
							             	<input type="text" class="form-control input-sm" placeholder="country" ng-model="purchaseData.country" readonly>
							             </div>
						             </div>
					             </div>
				            </div>

				            <div class="form-group">
								<label class="col-md-4 control-label">Source Location <span class="font-red"> *</span></label>
								<div class="col-md-7">
									<selectivity list="locationList" property="grnData.locId" id="srclocation" ></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Destination Location <span class="font-red"> *</span></label>
								<div class="col-md-7">
									<selectivity list="locationList" property="grnData.dstLocId" id="dstlocation"></selectivity>
								</div>
							</div>
							<div class="form-group" data-ng-if="qc">
								<label class="col-md-4 control-label">QC Location <span class="font-red"> *</span></label>
								<div class="col-md-7">
									<selectivity list="locationList" property="grnData.qcLocationId" id="qclocation"></selectivity>
								</div>
							</div>
				            </div>
						<div class ="col-md-6">
							<div class="form-group">
								<label class="col-md-4 control-label">Purchase Order <span class="font-red"> *</span></label>
								<div class="col-md-7">
									<selectivity list="poList" property="grnData.poId" id="pOrderNo"></selectivity>
								</div>

								<span> <i class="fa fa-list-alt text-dark text"
									title="View Purchase Quote"
									style="padding-left: 0px; padding-top: 7px;"
									data-ng-click="getPurchaseInfo()"></i>
								</span>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Purchase Type</label>
								<div data-ng-if="grnData.poType=='Consignment Po'">
									<div class="col-md-4">
										<input type="text" class="form-control input-sm" ng-model="grnData.poType" readonly>
									</div>
									<div class="col-md-3 no-padding padding-right-12">
										<input type="text" class="form-control input-sm" ng-model="grnData.conTransferNo" readonly>
									</div>
								</div>
								<div class="col-md-7" data-ng-if="grnData.poType!='Consignment Po'">
									<input type="text" class="form-control input-sm" ng-model="grnData.poType" readonly>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Requisition No</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" ng-model="grnData.poRequisition" readonly>
								</div>
								<span> <i class="fa fa-list-alt text-dark text"
									title="View Requisition Details"
									style="padding-left: 0px; padding-top: 7px;"
									data-ng-click="getReqInfo()"></i>
								</span>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Mode of Transport <span class="font-red"> *</span></label>
								<div class="col-md-7">
									<select class="form-control input-sm" data-ng-model="grnData.transMode">
										<option value>Select</option>
										<option value=1>Person</option>
										<option value=2>Courier</option>
									</select>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Invoice No</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" ng-model="grnData.invoiceNo">
								</div>

							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Invoice Date </label>
								<div class="col-md-7">
									<div class='input-group date datetimepick'>
										<div class="dropdown">
											<a class="dropdown-toggle" id="despatchdate" role="button"
												data-toggle="dropdown" data-target="#" href="#">
												<div class="input-group">
													<input type="text" class="form-control"
														placeholder="dd/mm/yyyy" name="Permission Date"
														data-validator="required" data-valid-method="submit"
														data-message-id="Despatched Date"
														data-ng-model="grnData.invoiceDate"
														style="padding-right: 107px;"><span
														class="input-group-addon"><i
														class="glyphicon glyphicon-calendar"></i></span>
												</div>
											</a>
											<ul class="dropdown-menu" role="menu"
												aria-labelledby="dLabel">
												<datetimepicker
													data-ng-model="grnData.invoiceDate"
													data-on-set-time="grnData.invoiceDate = onDateSet(newDate)"
													data-datetimepicker-config="{ dropdownSelector: '#despatchdate',startView:'day', minView:'day'}" />
											</ul>
										</div>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Delivery Order
									No</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" data-ng-model="grnData.delOrderNo">
								</div>

							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Delivery Order
									Date </label>
								<div class="col-md-7">
									<div class='input-group date datetimepick'>
										<div class="dropdown">
											<a class="dropdown-toggle" id="deliverydate" role="button"
												data-toggle="dropdown" data-target="#" href="#">
												<div class="input-group">
													<input type="text" class="form-control"
														placeholder="dd/mm/yyyy" name="Permission Date"
														data-validator="required" data-valid-method="submit"
														data-message-id="Despatched Date"
														data-ng-model="grnData.delOrderDate"
														style="padding-right: 107px;"><span
														class="input-group-addon"><i
														class="glyphicon glyphicon-calendar"></i></span>
												</div>
											</a>
											<ul class="dropdown-menu" role="menu"
												aria-labelledby="dLabel">
												<datetimepicker
													data-ng-model="grnData.delOrderDate"
													data-on-set-time="grnData.delOrderDate = onDateSet(newDate)"
													data-datetimepicker-config="{ dropdownSelector: '#deliverydate',startView:'day', minView:'day'}" />
											</ul>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-12">
		        			<tabset justified="true" class="tab-container">
						        <tab heading="Order Details" >
				        		<div role="content">
							    	<div class="widget-body no-padding">
							    	<div class="table-responsive clear col-sm-12 padding-top-10">
										<table id="dt_basic"
										         class="table table-striped table-bordered table-hover dataTable no-footer"
										         role="grid" aria-describedby="dt_basic_info">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="sorting  width_10">Item Code</th>
													<th  class="sorting  width_10">Item Name</th>
													<th  class="sorting width_7">Price</th>
													<th class="sorting width_7">Pending Qty</th>
													<th class="sorting  width_7">Receiving Qty</th>
													<th class="sorting  width_5">QC</th>
													<th  class="sorting width_5">Info</th>
												</tr>
											</thead>

											<tbody ng-repeat="(trIndex, row) in grnData.grnTables">
												<tr>
													<td class="width_10">
															<input type="hidden" class="form-control input-sm" ng-model="row.dtlItemId" name="dtlItemId" />
															<input type="text" class="form-control input-sm" ng-model="row.dtlItemCode" name="dtlItemCode"
																readonly="readonly" />
													</td>

													<td class="width_10">
																<input type="text" class="form-control input-sm" ng-model="row.dtlItemName" name="dtlItemName"
																	readonly="readonly" />
													</td>

													<td class="width_7">
																<input type="text" class="form-control input-sm" ng-model="row.dtlPrice" name="dtlPrice"
																	readonly="readonly" style="text-align: right;" />
													</td>
													<td class="width_7">
																<input type="text" class="form-control input-sm" ng-model="row.pendingQty" name="pQty"
																	readonly="readonly" style="text-align: right;" />
													</td>
													<td class="width_7" data-ng-if="!isEdit">
																<input type="text" class="form-control input-sm" ng-model="row.dtlQty" name="dQty" style="text-align: right;" ng-disabled="grnData.poType!='Regular'" />
																<input type="hidden" class="form-control input-sm" ng-model="row.dtlPODtlId" name="dtlPODtlId" />
													</td>
													<td class="width_7" data-ng-if="isEdit">
																<input type="text" class="form-control input-sm" ng-model="row.dtlQty" name="dQty" readonly="readonly" style="text-align: right;" />
																<input type="hidden" class="form-control input-sm" ng-model="row.dtlPODtlId" name="dtlPODtlId" />
													</td>
													<td class="width_5" data-ng-if="!row.qualityCheck">

													</td>
													<td class="width_5" data-ng-if="row.qualityCheck">
															<button class="btn btn-sm ng-scope" type="button"
																class="btn btn-success" ng-click="getQCInfo(row)" ng-disabled="1==1" >
																<i class="fa fa-check-circle-o"></i>
															</button>
													</td>
													 <td class="width_5">
															<label class="col-xs-12"
																data-ng-click="getProductInfo(trIndex)"><span class="fa fa-expand"></span></label>
													</td>
												</tr>
											</tbody>
										</table>
										</div>
									</div>
								</div>
								</tab>
							<tab heading="Delivery Schedule" data-ng-if="isRate">
				        		<div  data-st-table="displayedCollectionDeliveryItem"
	        								data-st-safe-src="rowCollectionDeliveryItem">
										<table class="table table-striped table-bordered table-hover dataTable no-footer">
											 <thead class="dataTables-Main-Head">
										          <tr>
										          <th class="width_1 table-heading text-center">
										            <label class="i-checks m-b-none">
										             <input type="checkbox">
										             <i></i>
										            </label>
										           </th>
										          <th class="sorting width_7">Item Code</th>
										           <th class="sorting width_15">Item Name</th>
										            <th class="sorting width_7">Schedule Qty</th>
										            <th class="sorting width_7">Pending Qty</th>
										            <th class="sorting width_7">Receiving Qty</th>
										            <th class="sorting width_10" >Delivery Date</th>
										          </tr>
										     </thead>
											<tbody>
												<tr data-ng-repeat="schCollectionsDelivery in displayedCollectionDeliveryItem track by $index"
													ng-hide="schCollectionsDelivery.edit == '2'" >
													 <td >
											           <label class="i-checks m-b-none">
											             <input type="checkbox" ng-model="schCollectionsDelivery.select" ng-change="getScheduleQty(schCollectionsDelivery,false)"
											             ng-disabled="schCollectionsDelivery.schedulePendingQty == 0" >
											             <i></i>
											            </label></td>
													<td>{{schCollectionsDelivery.scheduleItemCode}}</td>
													<td>{{schCollectionsDelivery.scheduleItemName}}</td>
													<td style="text-align: right;">{{schCollectionsDelivery.scheduleQty}}</td>
													<td style="text-align: right;">{{schCollectionsDelivery.schedulePendingQty}}</td>
													<td><input type="text" style="text-align: right;" ng-model="schCollectionsDelivery.scheduleItemQty"
		           										placeholder="0" ng-focus="getCurrentQty(schCollectionsDelivery)" ng-blur="getScheduleQty(schCollectionsDelivery,true)"></td>
		           									<td>{{schCollectionsDelivery.scheduleItemDate}}</td>
												</tr>

											</tbody>
										</table>
									</div>
     		 							</tab>
							</tabset>
						</div>
					</div>
				</div>
				<!-- Form field end -->
				<!-- Button Action Div Start-->
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="submit"
								data-ng-click="onSubmit(grnData)"
								data-ng-if="!isEdit">
								<i class="fa fa-save"></i>
								Save
							</button>
							<button class="btn btn-success" type="submit"
								data-ng-click="onSubmit(grnData)"
								data-ng-if="isEdit">
								<i class="fa fa-save"></i>
								Update
							</button>
							<button class="btn btn-info ng-scope" type="button"
								class="btn btn-success" ng-click="reset()">
								<i class="fa fa-undo"></i>
								Reset
							</button>
							<button class="btn btn-danger" type="button"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i>Cancel
							</button>
						</div>
					</div>
				</div> <!-- Button Action Div End-->
			</form>	<!-- Form end -->
		</div> <!-- /panel-body -->
	</div>
</div>
