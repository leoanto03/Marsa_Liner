<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="custMasterForm" novalidate
				method="post">
				<div class="col-lg-12">
					<div class="col-lg-6">
						<h4>
							<b>For E-Invoice Malaysia</b>
						</h4>
						<div class="form-group">
							<label class="col-md-4 control-label">Vendor Name<span
								style="color: red;"></span>
							</label>
							<div class="col-md-6">
								<input type="text" class="form-control input-sm" name=vendorName
									ng-model="vendorMasterObject.vendorName">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">ID Type<span
								style="color: red;"></span>
							</label>
							<div class="col-md-2">
								<select class="form-control input-sm" name="typeID"
									friendly-name="typeID" ng-model="vendorMasterObject.typeID">
									<option value="IDCARD">Identification Card No.</option>
									<option value="PASSPORT">Passport No</option>
									<option value="BRN">Business Registration No</option>
									<option value="ARMYNO">Army No</option>
								</select>
							</div>
							<div class="col-md-4">
								<input type="text" class="form-control  input-sm" name="idType"
									friendly-name="idType" ng-model="vendorMasterObject.idType">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">City<span
								style="color: red;"></span>
							</label>
							<div class="col-md-6">
								<input type="text" class="form-control input-sm" name="cityName"
									ng-model="vendorMasterObject.cityName">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Country Code<span
								style="color: red;"></span>
							</label>
							<div class="col-md-6">
								<selectivity list="countryCodeList" id="countryCode"
									name="countryCode" property="vendorMasterObject.countryCode"
									ng-model="vendorMasterObject.countryCode"
									friendly-name="countryCode" form-name="vendormasterform"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">SST Registration Number<span
								style="color: red;"></span>
							</label>
							<div class="col-md-6">
								<input type="text" class="form-control input-sm" name="sstNumber"
									ng-model="vendorMasterObject.sstNumber">
							</div>
						</div>

					</div>
					<div class="col-lg-6" style="padding-top: 40px">

						<div class="form-group">
							<label class="col-md-4 control-label">Tel-Office No
								<span style="color: red;"></span>
							</label>
							<div class="col-md-6">
								<input type="text" class="form-control input-sm text-left"
									name="phno" ng-model="vendorMasterObject.phno">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">E-Mail
								<span style="color: red;"></span>
							</label>
							<div class="col-md-6">
								<input type="text" class="form-control input-sm text-left"
									name="email" ng-model="vendorMasterObject.email">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Tax Identification
								Number (TIN)<span style="color: red;"></span>
							</label>
							<div class="col-md-6">
								<input type="text" class="form-control input-sm text-left"
									name="tinNumber" ng-model="vendorMasterObject.tinNumber">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Postal Code<span
								style="color: red;"></span>
							</label>
							<div class="col-md-6">
								<input type="text" class="form-control input-sm"
									name="postalCode" ng-model="vendorMasterObject.postalCode">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">State<span
								style="color: red;"></span>
							</label>
							<div class="col-md-6">
								<selectivity list="stateList" id="stateCode" name="stateCode"
									property="vendorMasterObject.stateCode"
									ng-model="vendorMasterObject.stateCode"
									friendly-name="stateCode" form-name="vendormasterform"></selectivity>
							</div>
						</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button ng-model="add" class="btn btn-success" type="button"
								class="btn btn-success"
								ng-click="update(vendorMasterObject)">
								<i class="fa fa-save"></i> Update
							</button>

							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>

						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>