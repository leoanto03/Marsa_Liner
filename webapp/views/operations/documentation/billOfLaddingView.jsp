
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operations</a></li>
				<li><a>Document </a></li>
				<li><a data-ng-click="hi()">Bill Of Lading </a></li>
				<li><a x-ui-sref="">View</a></li>
			</ol>
		</div>
	
			<div class="panel panel-default">
				
				<div class="panel-body">
					<form class="form-horizontal" name="billAddForm" role="form"
						ng-submit="save(billAddForm,billData,billValidateData)">
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">

										<label class="col-md-6 control-label">BL Number </label>
										
										   <label class="col-md-6 text-left control-label"> {{billData.billNo}}</label>
										
										
									
									</div>
									
									
											<div class="form-group">
										<label class="col-md-6 control-label">Customer Name </label> 
										
										
										 <label class="col-md-6 text-left control-label"> {{billData.mloName}}</label>
										
									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Consignee</label> 
								
										 <label class="col-md-6 text-left control-label"> {{billData.consignee}}</label>
										
									
									</div>



									<div class="form-group">
										<label class="col-md-6 control-label">Voyage </label> 
									
										 <label class="col-md-6 text-left control-label"> {{billData.voyage}}</label>
										


									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Pod</label>
										
										 <label class="col-md-6 text-left control-label" name="pod" ng-model="billData.pod"> {{billData.pod}}</label>
											
										
									</div>
										<div class="form-group">
										<label class="col-md-6 control-label">FPod</label>
										
										 <label class="col-md-6 text-left control-label" name="pod" ng-model="billData.fpod"> {{billData.fpod}}</label>
											
										
									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Frieght To Be
											Paid</label> 
									
										 <label class="col-md-6 text-left control-label" name="fright" ng-model="billData.fright"> {{billData.fright}}</label>
										
									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Marks And
											Numbers </label>
								
											 <label class="col-md-6 text-left  control-label"> {{billData.marksandnumbers}}</label>
												</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Decription Of
											Goods And Packers </label>
									
										 <label class="col-md-6 text-left  control-label"> {{billData.descofgoods}}</label>
									

									</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 control-label">Consignee
									Area </label>
									<label class="col-md-6 text-left  control-label"> {{billData.consigneeMloArea}}</label>
								
							</div>


								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-6 control-label">BL Date </label> 
								
										 <label class="col-md-6 text-left control-label"> {{billData.billDate}}</label>
										
									</div>


									<div class="form-group">
										<label class="col-md-6 control-label">Shipper </label>
								
 									<label class="col-md-6 text-left control-label"> {{billData.shipper1}}</label>
							
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">Notify </label>
								
											<label class="col-md-6 text-left control-label"> {{billData.notify}}</label>
									
									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Service</label> 
										<label class="col-md-6 text-left control-label"> {{billData.service}}</label>
											
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">Place Of
											Delivery</label>
											
											<span ng-if="billData.shipper!='C00103'">
												<label class="col-md-6 text-left control-label"> {{billData.place}}</label>
											</span>
											<span ng-if="billData.shipper=='C00103'">
												<label class="col-md-6 text-left control-label"> {{billData.placeOfdelivery}}</label>
											</span>

									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">No Of Bills Of
											Ladding</label>
										<label class="col-md-6 text-left control-label"> {{billData.nobillofladding}}</label>
										



									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">No Of Packages </label>
											<label class="col-md-6 text-left control-label"> {{billData.noofpackers}}</label>
										
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">Gross Weight </label> 
									
										<label class="col-md-6 text-left control-label"> {{billData.grossweight}}</label>
								
									</div><div class="form-group">
										<label class="col-md-6 control-label">Consignee
									Address </label> 
									
										<label class="col-md-6 text-left control-label"> {{billData.consigneeMloAddr}}</label>
								
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">Consignee
									Address1 </label> 
									
										<label class="col-md-6 text-left control-label"> {{billData.consigneeMloAddr1}}</label>
								
									</div>
									
								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>



									<div class="form-group">
										<label class="col-md-6 control-label">Sailing Date </label> 
									
										<label class="col-md-6 text-left control-label"> {{billData.sailDate}}</label>
											
										
									</div>

									<div class="form-group">

										<label class="col-md-6 control-label">Loading No </label> <label
											class="col-md-1 control-label"> </label>
									
											<label class="col-md-6 text-left control-label"> {{billData.loading}}</label>
											
									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Vessel</label>
										<label class="col-md-6 text-left control-label"> {{billData.vessel}}</label>
											
									
									</div>


									<div class="form-group">
										<label class="col-md-6 control-label">Pol </label>
									
										<label class="col-md-6 text-left control-label"> {{billData.pol}}</label>
								
									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Pre carriage By</label>
										
										
										<label class="col-md-6 text-left control-label"> {{billData.carriage}}</label>
											
									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Agent Name And
											Ref</label>
										
											<label class="col-md-6 text-left control-label"> {{billData.agent}}</label>
											
										
									</div>
									<div class="form-group">
										<label class="col-md-6 control-label">Value of Receipt</label>
						
											<label class="col-md-6 text-left control-label"> {{billData.recept}}</label>
											
									</div>

									<div class="form-group">
										<label class="col-md-6 control-label">Measurement</label> 
									
								<label class="col-md-6 text-left control-label"> {{billData.mesurement}}</label>
											
									</div>
									<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Consignee
									Tel Office No </label>
								<label class="col-md-6 text-left control-label"> {{billData.consigneeMloTelex}}</label>
							</div>

								</fieldset>
							</div>


						</div>
						<div class="form-actions">
							<div class="row">
								<div class="col-md-12">
<!-- 									<button class="btn btn-success" type="submit"> -->
<!-- 										<i class="fa fa-save"></i> Print -->
<!-- 									</button> -->
									
									<button class="btn btn-danger" ng-click="cancel()"
										type="button">
										<i class="fa fa-close"></i> Cancel
									</button>
          <button class="btn btn-success" ng-click="print()"
          type="button">
          <i class="fa fa-close"></i> Print
         </button>

								</div>
							</div>
						</div>

					</form>
				</div>
			</div>
		</div>
	</div>
