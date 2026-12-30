<style>
.bootstrap-datetimepicker-widget .btn{
  display:none !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="BunkerEnquiryForm"
				ng-submit="save(BunkerEnquiryForm,BunkerEnquiry,BunkerEnquiryDataValidateData)"
				novalidate>
			<input type="hidden" ng-model="BunkerEnquiry.vendorCode" >
			<input type="hidden" ng-model="BunkerEnquiry.vendorCurrCode" >
				<input type="hidden" ng-model="BunkerEnquiry.vendorExgRate" >
				
				
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label"> Supplier Name </label>
								<div class="col-md-6 inputGroupContainer" >
									<selectivity list="supplierList"
										property="BunkerEnquiry.supplierName" id="supplierCode" ng-change="onChangeSupplierName(supplierName)" ng-model="BunkerEnquiry"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Date</label>
								<div class="col-md-6 inputGroupContainer">
             						<ng-bs3-datepicker data-ng-model="BunkerEnquiry.qdate" name="fromDate" id="qdate"/>
								</div>
							</div>
							<!-- <div class="form-group">
								<label class="col-md-4 control-label"> Bunker Quotation No</label>
								<div class="col-md-6 inputGroupContainer">
									<selectivity list="quotationList"
										property="BunkerEnquiry.bunkerQuotationNo" id="bunkerRequest"></selectivity>

								</div>
							</div> -->
							<div class="form-group">
								<label class="col-md-4 control-label"> Bunker Request No</label>
								<div class="col-md-6 inputGroupContainer">
									  <selectivity list="bunkerList"
										property="BunkerEnquiry.bunkerRequestNo" id="bunkerRequest"></selectivity>  
<!-- 									<input class="form-control" ng-model="BunkerEnquiry.bunkerRequestNo" id="txtBunkerRequest" ng-disabled="true" />
 -->								</div>
							</div>

							<!--<div class="form-group">
								<label class="col-md-4 control-label"> Fuel Type</label> <label
									class="col-md-4 control-label"> Quantity </label>
							</div>


								<div class="form-group">
								<label class="col-md-4 control-label"> Fuel Oil</label>
								<div class="col-md-6 inputGroupContainer">
									<input type="text" class="form-control input-sm text-right" name="fueloil"
										id="fueloil" ng-model="BunkerEnquiry.fueloil" /> <span
										class=" add-on"></span>

								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Gas Oil</label>
								<div class="col-md-6 inputGroupContainer">


									<input type="text" class="form-control input-sm text-right" name="gasoil"
										id="gasoil" ng-model="BunkerEnquiry.gasoil" /> <span
										class="add-on "></span>
								</div>
							</div>

						 <div class="form-group">
								<label class="col-md-4 control-label"> Miscellaneous</label>
								<div class="col-md-6 inputGroupContainer">

									<input type="text" class="form-control input-sm text-right"
										name="miscellaneous" id="miscellaneous"
										ng-model="BunkerEnquiry.miscellaneous" /> <span
										class="add-on"></span>

								</div>
							</div>
 
							<div class="form-group">
								<label class="col-md-4 control-label"> Remarks</label>
								<div class="col-md-6 inputGroupContainer">

									<textarea class="form-control input-sm" name="remarks"
										id="remarks" ng-model="BunkerEnquiry.remarks" rows="5"> </textarea>


								</div>
							</div> -->
						</fieldset>
					</div>
				</div>


				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="submit" ng-if="!isEdit">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success"
								ng-if="isEdit" type="submit">
								<i class="fa fa-save"></i> Update
							</button>
							<!-- <button class="btn btn-primary"
								type="button"
								ng-click="email(BunkerEnquiry)">
								<i class="fa "></i> Send Mail
							</button>
							<button class="btn btn-primary" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button> -->
							<button class="btn btn-danger" ng-click="cancelb()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
