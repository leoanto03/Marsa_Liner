<style>
 table.dataTable thead .sorting:after { 
   content: ""; 
 } 
 select{ 
 -webkit-appearance: none; 
   padding: 0; 
  text-indent: 8px; 
   padding : 0 !important; 
 } 
 .input-group-addon{ 
 display:none !important; 
 }
 .form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control 


 { 
  background-color:white !important; 
  border:0px !important; 
 } 
 .b-grey{ 
 border:0px !important;
}
</style>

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
							<fieldset ng-disabled="viewDisable">
								<div class="form-group">
									<label class="col-md-5 control-label"> Purchase Order No. </label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="purchaseOrderNo" ng-model="purchaseOrder.purchaseOrderNo" readonly> 
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label"> Voyage </label>
									<div class="col-md-7 inputGroupContainer">
											<input type="text" class="form-control input-sm" id="voyage" ng-model="purchaseOrder.voyage" readonly> 
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label"> Supplier Name </label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="supplierName" ng-model="purchaseOrder.supplierName" readonly> 
									</div>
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
					<div class="col-sm-12 col-md-12 col-lg-12">
										<div class="table-responsive">
										<br>
					<br>
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1"></th>
								<th colspan=1 class="width_10 text-center">Type of Fuel</th>
								<th colspan=1 class="width_10 text-center">Qty Req(Mt)</th>
								<th colspan=1 class="width_10 text-center">Grade</th>								
								<th colspan=1 class="width_10 text-center">Amount/unit</th>
								<th colspan=1 class="width_11 text-center">Qty Supplied(Mt)</th>
								<th colspan=1 class="width_10 text-center">Platts Bunkerwire</th>
								<th colspan=1 class="width_10 text-center">BW Platts - Port</th>
								<th colspan=1 class="width_11 text-center">Amount</th>
							</tr>
						</thead>
						
						<tbody ng-repeat="(trIndex, row) in purchaseOrder.purchaseTable">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.section" id="section{{$index}}"><i></i></label></td>
								<td><input class="form-control input-sm" type="text" ng-model="row.typeOfFuel"
								name="typeOfFuel{{$index}}" disabled></td>
								<td><input class="form-control input-sm" type="text" ng-model="row.qtyReq | number:2"
								name="qtyReq{{$index}}" disabled></td>
								<td><input class="form-control input-sm" type="text"
									ng-model="row.grade" id="grade{{$index}}" disabled></td>
								<td><input class="form-control input-sm" type="text"
									ng-model="row.amountUnit | number:2" id="amountUnit{{$index}}" disabled></td>
								<td><input class="form-control input-sm" type="text" ng-model="row.qtySupplied | number:2" ng-keyup="calculateQty(row.qtySupplied,$index,row)" disabled></td>
								<td><input class="form-control input-sm" type="text" ng-model="row.marketRateDtl" disabled></td>
								<td><input class="form-control input-sm" type="text" ng-model="row.bwPlattsPort" id="bwPlattsPort{{$index}}" disabled></td>
								<td><input class="form-control input-sm" type="text"
									ng-model="row.amount | number:2" id="amount{{$index}}" name="amount{{$index}}" disabled>
								</td>
							</tr>
							
						</tbody>

					</table>

					<div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset ng-disabled="viewDisable">
							<div class="form-group">
								<label class="col-md-2 col-md-offset-6 text-right control-label">Total</label>
								<div class="col-md-2">
									<input type="text" class="form-control input-sm"
										id="quantity" name="quantity"
										ng-model="purchaseOrder.totalBunkerQty  | number:2" readonly>
								</div>
								<div class="col-md-2">
									<input type="text" class="form-control input-sm"
										id="totalAmount" name="totalAmount"
										ng-model="purchaseOrder.totalBunkerValue  | number:2" readonly>
								</div>
							</div>
							</fieldset>
							<br>
							<br>
					</div>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset ng-disabled="viewDisable">
							<div class="form-group">
								<label class="col-md-5 control-label"> Supplied Date </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group date datetimepick" id="supDate">
								          <input type="text" class="form-control input-sm" name="Supplier Date" id="supplierDate" 
								          ng-model="purchaseOrder.supplierDate" placeholder='dd/mm/yyyy'/>
								          <span class="input-group-addon add-on">
								           <span class="glyphicon glyphicon-calendar"></span>
								          </span>
								        </div>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label"> Due Date </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group date datetimepick" id="supDate">
								          <input type="text" class="form-control input-sm" name="Supplier Date" id="supplyDate" 
								          ng-model="purchaseOrder.supplyDate" placeholder='dd/mm/yyyy'/>
								          <span class="input-group-addon add-on">
								           <span class="glyphicon glyphicon-calendar"></span>
								          </span>
								        </div>
								</div>
							</div>
							
							<div class="form-group">
									<label class="col-md-5 control-label"> Nomination Date </label>
									<div class="col-md-7 inputGroupContainer">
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
				
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset ng-disabled="viewDisable">
							<div class="form-group">
								<label class="col-md-5 control-label"> Created By </label>
								<div class="col-md-7 inputGroupContainer">
									<input type="text" class="form-control input-sm" id="crtBy" ng-model="purchaseOrder.crtBy" readonly> 
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label"> Modified By </label>
								<div class="col-md-7 inputGroupContainer">
									<input type="text" class="form-control input-sm" id="crtBy" ng-model="purchaseOrder.modifiedBy" readonly> 
								</div>
							</div>
							
								<div class="form-group">
									<label class="col-md-5 control-label"> Credit Note No </label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="creditNo"   ng-model="purchaseOrder.creditNo"/>  
									</div>
								</div>
							<!-- <div class="form-group">
									<label class="col-md-5 control-label">Platts Bunkerwire</label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control input-sm"    id="marketRate"   ng-model="purchaseOrder.marketRate"/>  
									</div>
								</div> -->
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset ng-disabled="viewDisable">
							<div class="form-group">
								<label class="col-md-5 control-label"> Created Date </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group date datetimepick" id="crtDate">
								          <input type="text" class="form-control input-sm" name="Created Date" 
								          ng-model="purchaseOrder.crtDate" placeholder='dd/mm/yyyy'/>
								          <span class="input-group-addon add-on">
								           <span class="glyphicon glyphicon-calendar"></span>
								          </span>
								        </div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label"> Modified Date </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group date datetimepick" id="modifiedDate">
								          <input type="text" class="form-control input-sm" name="Modified Date"
								          ng-model="purchaseOrder.modifiedDate" placeholder='dd/mm/yyyy'/>
								          <span class="input-group-addon add-on">
								           <span class="glyphicon glyphicon-calendar"></span>
								          </span>
								    </div>
								</div>
								
								
									<div class="form-group">
								<label class="col-md-5 control-label"> Invoice No </label>
								<div class="col-md-7 inputGroupContainer">
									<textarea class="form-control input-sm" rows="1" style="resize:none" id="remarks" ng-model="purchaseOrder.remarks"></textarea> 
								</div>
							</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset ng-disabled="viewDisable">
								<!-- <div class="form-group">
									<label class="col-md-5 control-label">BW Platts - Port</label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="portSubField"   ng-model="purchaseOrder.portSubField"/>  
									</div>
								</div> -->
								<div class="form-group">
									<label class="col-md-5 control-label"> BDN No. </label>
									<div class="col-md-7 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="bndNo" ng-model="purchaseOrder.bndNo"/>  
									</div>
								</div>
						</fieldset>
					</div>
						 	<div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12">
        <div class="form-group" ng-if="purchaseOrder.uploadfiles.length > 0">
            <label class="col-md-5 control-label text-right">Uploaded Files</label>
            <div class="col-md-7">
                <div class="col-md-12" ng-repeat="file in purchaseOrder.uploadfiles" style="padding-bottom: 5px;">
                    <a ng-click="viewAndDownloadFile(file.filepath, file.filename)" 
                       style="color: #00879e; cursor: pointer; text-decoration: underline;">
                        {{$index + 1}}) {{file.filename}}
                    </a>
                </div>
            </div>
        </div>
    </div>
</div>
					 
				</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" ng-click="printPurchaseOrder(purchaseOrder.purchaseOrderNo)" type="button">
								<i class="glyphicon glyphicon-print"></i> Print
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

