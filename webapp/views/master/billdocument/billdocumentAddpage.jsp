
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Master</a></li>
				<li><a>General</a></li>
				<li><a x-ui-sref="app.master.phc.bill">Bill</a></li>
				<li><a x-ui-sref="">Add</a></li>
			</ol>
		</div>
		<div class="wrapper-md">
			<div class="panel panel-default">

				<div class="panel-body">
					<form class="form-horizontal" name="billAddForm" role="form" novalidate method="post">
						<div class="row">
							<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
								<fieldset>
									<div class="form-group " ng-if="billValidateData.feeIdEdit">
										<label class="col-md-4 control-label">Fee ID<span
											style="color: red;"></span> </label> <label
											class="col-md-1 control-label"
											ng-if="billValidateData.isEdit">{{billData.feeId}}</label>
										<div class="col-md-5">
											<input type="text" class="form-control input-sm" name="feeId"
												ng-model="billData.feeId" ng-if="!billValidateData.isEdit">
										</div>
									</div>


									<div class="form-group">
										<label class="col-md-4 control-label">Location Name<span
											style="color: red;">*</span>
										</label>
										<div class="col-md-5">
											<selectivity list="locationList" property="billData.location" ng-model="billData.location"
												id="location" name="Location Name" validation="required" friendly-name="Location Name"
												form-name="billAddForm"></selectivity>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-4 control-label">Payer Name <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-5">
											<selectivity list="mloList" property="billData.mloName" ng-model="billData.mloName" 
												id="mloName" name="Customer Name" validation="required" friendly-name="Customer Name"
												form-name="billAddForm"></selectivity>
										</div>
									</div>


									<div class="form-group">
										<label class="col-md-4 control-label">Bill Amount<span
											style="color: red;"> *</span> </label>
										<div class="col-md-5">
											<input type="text" class="text-right form-control input-sm"
												placeholder="0.000" name="billamount"
												ng-model="billData.billamount" validation="required" friendly-name="Bill Amount" />
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-4 control-label">Document Amount<span
											style="color: red;"> *</span> </label>
										<div class="col-md-5">
											<input type="text" class="text-right form-control input-sm"
												placeholder="0.000" name="Document Amount"
												ng-model="billData.documentamount"  validation="required" friendly-name="Document Amount" />
										</div>
									</div>									
									<div class="form-group">
										<label class="col-md-4 control-label"> Bill Fee  </label>
										<div class="col-md-5">
											<div class="checkbox">
												<label class="i-checks"> <input type="checkbox" class="checkbox style-0"
													id="isActive" name="Bill Fee" ng-model="billData.billfees"  
													data-ng-true-value="'Y'" data-ng-false-value="'N'" />
													<i></i> </label>
											</div>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-4 control-label"> Document Fee  </label>
										<div class="col-md-5">
											<div class="checkbox">
												<label class="i-checks"> 
													<input type="checkbox" class="checkbox style-0"
													 id="isActive" name="Document Fee" ng-model="billData.documentfees"
													  data-ng-true-value="'Y'" data-ng-false-value="'N'" />
													<i></i> </label>
											</div>
										</div>
									</div>
								</fieldset>
							</div>
						</div>
						<div class="row text-center">
							<div class="row">
								<div class="col-md-12">									
									<button class="btn btn-success" 
										class="btn btn-success" ng-if="!billData.isEdit"  type="button" ng-click="validate(billAddForm,billData,billValidateData)">
										<i class="fa fa-plus"></i>Save
									</button>
									<button class="btn btn-success" type="button"
										class="btn btn-success" ng-if="billData.isEdit" ng-click="validate(billAddForm,billData,billValidateData)">
										<i class="fa fa-save"></i>Update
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
	</div>
</div>
