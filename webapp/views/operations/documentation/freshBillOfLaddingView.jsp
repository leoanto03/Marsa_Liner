
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operations</a></li>
				<li><a>Document </a></li>
				<li><a x-ui-sref="">Fresh Bill Of Lading </a></li>
				<li><a x-ui-sref="">ADD</a></li>
			</ol>
		</div>
		
			<div class="panel panel-default">
<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="panel-body">
					<form class="form-horizontal" name="billAddForm" role="form"
						ng-submit="save(billAddForm,billData,billValidateData)">
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group " ng-if="billValidateData.billNoEdit">
										<label class="col-md-4 control-label">BL Number<span
											style="color: red;"></span> </label> <label
											class="col-md-1 control-label"
											ng-if="billValidateData.isEdit">{{billData.billNo}}</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm"
												name="billNo" ng-model="billData.billNo"
												ng-if="!billValidateData.isEdit">
										</div>
									</div>


									<div class="form-group">
										<label class="col-md-6 control-label">Customer <span
											style="color: red;">*</span> </label>
										<div class="col-md-6">

											<selectivity list="mloList" ng-model="billData.mloName" property="billData.mloName"
												id="mloName"  id="mloName"  object="mloName"  name="mloName"
					             validation="required" friendly-name="Customer" form-name="billAddForm" disabled=true></selectivity>
										</div>
									</div>


									<div class="form-group">
										<label class="col-md-6 control-label">Agent Name And
											Ref</label> <label class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="agent" ng-model="billData.agent"  ng-disabled=true>

										</div>
									</div>




									<div class="form-group">
										<label class="col-md-5 col-md-offset-1 control-label">Vessel</label>
										<div class="col-md-6 inputGroupContainer">
											<selectivity list="vesselList" ng-model="billData.vesselId" property="billData.vesselId"
												id="vesselId"  disabled=true></selectivity>
										</div>
									</div>





							
									<!-- 	<div class="form-group">
										<label class="col-md-6 control-label">Vessel</label>
										<div class="col-md-6">
											<select class="form-control input-sm"
												ng-model="billData.vesselName" name="vesselName" required
												data-ng-options="r.vesselId as r.vesselName for r in vesselList"
												ng-change="onChangeVessel(billData.vesselName)">
												<option value="" selected="selected">Select</option>
											</select>
										</div>
									</div>

 -->
									<div class="form-group">
										<label class="col-md-6 control-label">POL<span
											style="color: red;">*</span> </label>
										<div class="col-md-6">

											<selectivity list="polList" ng-model="billData.pol" id="pol" property="billData.pol"
											 id="pol"  object="pol"  name="pol"
					             validation="required" friendly-name="POL" form-name="billAddForm"  disabled=true></selectivity>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Pre carriage By</label>
										<label class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="carriage" ng-model="billData.carriage"  ng-disabled=true>

										</div>
									</div>

									<div class="form-group">
										<label class="col-md-6 control-label"> Marks And
											Numbers </label> <label class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="marksandnumbers" ng-model="billData.marksandnumbers"  ng-disabled=true>

										</div>


									</div>


									<div class="form-group">
										<label class="col-md-6 control-label">Gross Weight </label> <label
											class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="grossweight" ng-model="billData.grossweight"  ng-disabled=true>

										</div>


									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">Freight Details
											Changes </label> <label class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="frightdetail" ng-model="billData.frightdetail"  ng-disabled=true>

										</div>


									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-6 control-label">Shipper<span
											style="color: red;">*</span> </label>
										<div class="col-md-6">

											<selectivity list="payerList" ng-model="billData.payer"
												id="shipperName" property="billData.payer"
												 id="payer"  object="payer"  name="payer"
					             validation="required" friendly-name="PAYER" form-name="billAddForm"  disabled=true></selectivity>
										</div>
									</div>


<div class="form-group">
										<label class="col-md-6 control-label">Shipper Address </label>
										<div class="col-md-6">

											<input type="text" class="text-left form-control input-sm"
												name="shipperAddress" ng-model="billData.shipperAddress" ng-disabled=true>
										</div>
									</div>



									<div class="form-group">
										<label class="col-md-6 control-label">Consignee</label> <label
											class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="consignee" ng-model="billData.consignee"  ng-disabled=true>

										</div>
									</div>

									<div class="form-group form-group-label-left">
										<label class="col-md-5 col-md-offset-1 control-label">Voyage</label>
										<div class="col-md-6 inputGroupContainer">
											<selectivity list="voyageList" ng-model="billData.voyageNo" property="billData.voyageNo"
												id="voyageNo"  disabled=true></selectivity>
										</div>
									</div>





									<!-- 	<div class="form-group">
										<label class="col-md-6 control-label">Voyage</label><label
											class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<select class="form-control input-sm"
												ng-model="billData.voyage2" name="voyage2" required
												data-ng-options="r.voyageNo as r.voyageNo for r in voyageList"
												ng-change="onChangeVoyage(billData.voyage2)";>
												<option value="" selected="selected">Select</option>
											</select>
										</div>
									</div> -->

									<div class="form-group">
										<label class="col-md-6 control-label">POD<span
											style="color: red;">*</span> </label>
										<div class="col-md-6">

											<selectivity list="podList" ng-model="billData.pod" id="pod" property="billData.pod"
											 id="pod"  object="pod"  name="pod"
					             validation="required" friendly-name="POD" form-name="billAddForm"  disabled=true></selectivity>
										</div>
									</div>


									<div class="form-group">
										<label class="col-md-6 control-label">Freight To Be
											Paid</label> <label class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="fright" ng-model="billData.fright"  ng-disabled=true>

										</div>


									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">NO. OF PKGS </label> <label
											class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="noofpackers" ng-model="billData.noofpackers"  ng-disabled=true>

										</div>


									</div>


									<div class="form-group">
										<label class="col-md-6 control-label">Mesurement</label> <label
											class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="mesurement" ng-model="billData.mesurement"  ng-disabled=true>

										</div>
									</div>

								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>

									<div class="form-group">
										<label class="col-md-6 control-label">Payer Reference
										</label> <label class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="payerref" ng-model="billData.payerref"  ng-disabled=true>

										</div>


									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Notify </label> <label
											class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="notify" ng-model="billData.notify"  ng-disabled=true>

										</div>


									</div>

									<div class="form-group form-group-label-left">
										<label class="col-md-5 col-md-offset-1 control-label">Service</label>
										<div class="col-md-5 inputGroupContainer">
											<label class="col-md-7 control-label text-left">{{billData.sectorId}}</label>
										</div>
									</div>




									<!-- <div class="form-group">
										<label class="col-md-6 control-label">Service</label><label
											class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm" id="service"
												ng-model="billData.service" readonly>
										</div>
									</div>
 -->

									<div class="form-group">
										<label class="col-md-6 control-label">Place Of
											Delivery</label> <label class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="place" ng-model="billData.place"  ng-disabled=true>

										</div>


									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Value of Recept</label>
										<label class="col-md-1 control-label"> </label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="recept" ng-model="billData.recept"  ng-disabled=true>

										</div>
									</div>



									<div class="form-group">
										<label class="col-md-6 control-label">Decription Of
											Goods And Packers </label> <label class="col-md-1 control-label">
										</label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="descofgoods" ng-model="billData.descofgoods"  ng-disabled=true>

										</div>


									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">Temp Control
											Instructions </label> <label class="col-md-1 control-label">
										</label>
										<div class="col-md-6">
											<input type="text" class="text-left form-control input-sm"
												name="temp" ng-model="billData.temp"  ng-disabled=true>

										</div>

									</div>
								</fieldset>
							</div>

						</div>


	<div class=""  >
					<table class="table table-striped b-t b-light">
						<tr>
 							<th colspan=1 class="width_10 text-center">CONT #</th>
							<th colspan=1 class="width_10 text-center">CONT TYPE</th>
							<th colspan=1 class="width_10 text-center">CONT SIZE</th>
						</tr>
						<tbody ng-repeat="(trIndex, row) in billData.containerDetails"
							>
							<tr>
								 
								<td class=" width_10">
									<div class="row">
										<div class="col-xs-12">
										<input type="text" class="text-left form-control input-sm"
												name="temp" ng-model="row.contNo" ng-disabled=true>
										 
										</div>
									</div>
								</td>
								<td class=" width_10"><input type="text" class="text-left form-control input-sm"
												name="temp" ng-model="row.contType" ng-disabled=true></td>
								<td class=" width_9"><input type="text" class="text-left form-control input-sm"
												name="temp" ng-model="row.contSize" ng-disabled=true></td>
								 
							</tr>
							 
						</tbody>
					</table>
				 
				</div>


						<div class="form-actions">
							<div class="row">
								<div class="col-md-12">
									<button class="btn btn-success"
										ng-click=print() type="button">
										<i class="fa fa-save"></i> Print
									</button>
									 

									<button class="btn btn-danger" ng-click="cancel()"
										type="button">
										<i class="fa fa-close"></i> Cancel
									</button>
								</div>
							</div>
						</div>
					</form>
				</div>
			</div>
		</div>
	</div>
