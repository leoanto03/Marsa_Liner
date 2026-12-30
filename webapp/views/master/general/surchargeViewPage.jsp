<style>
table.dataTable thead .sorting:after {
	content: "";
}

select {
	-webkit-appearance: none;
	padding: 0;
	text-indent: 8px;
	padding: 0 !important;
}

.input-group-addon {
	display: none !important;
}

.form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control
	{
	background-color: white !important;
	border: 0px !important;
}

.b-grey {
	border: 0px !important;
}
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="surchargeMasterForm" novalidate
				method="post">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset ng-disabled="viewDisable">
							<div class="form-group" ng-if="surchargeData.isEdit">
								<label class="col-md-6 control-label"> Surcharge Code </label> 
								<div class="col-md-5">
									<input  class="form-control input-sm"
										name="surchargeCode" 
										ng-model="surchargeData.surchargeCode">
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-6 control-label"> Surcharge Name
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										name="surchargeName" ng-model="surchargeData.surchargeName"
										validation="required" friendly-name="Surcharge Name">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-6 control-label">Account Head Name
								</label>
								<div class="col-md-5">
									<select class="form-control input-sm"
										ng-model="surchargeData.accountHeadCode"
										ng-options="acc.id as acc.text for acc in accountList">
										<option value=""></option>
									</select>
								</div>


							</div>

							<div class="form-group">
								<label for="inputPassword" class="control-label col-md-6">Description</label>
								<div class="col-md-5">
									<textarea ng-model="surchargeData.description"
										class="form-control input-sm resize-none" rows="2"></textarea>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-6 control-label"> Active </label>

								<div class="col-md-5" ng-if="surchargeData.isActive==true">
									<input type="text" class="text-left form-control input-sm"
										value="Yes" name="isActive">

								</div>
								<div class="col-md-5" ng-if="surchargeData.isActive==false">
									<input type="text" class="text-left form-control input-sm"
										value="No" name="isActive">
								</div>


							</div>
							                <div class="form-group">
        <label class="col-md-6 control-label"> Created By
         </label>
            <div class="col-md-4">
                <label class="col-md-12 control-label" style="text-align: left;">{{surchargeData.createdBy}}</label>
        </div>
        </div>
               <div class="form-group">
        <label class="col-md-6 control-label">  Created Date
         </label>
                 <div class="col-md-4">
                <label class="col-md-12 control-label" style="text-align: left;">{{surchargeData.createdDate}}</label>
        </div>
        </div>


						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset ng-disabled="viewDisable">
							<div class="form-group">
								<label class="col-md-4 control-label">Row ID</label>
								<div class="col-md-5">
									<input type="text" class="text-left form-control input-sm"
										name="rowId" ng-model="surchargeData.rowId" >
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label">Surcharge
									Declaration</label>

								<div class="col-md-5" ng-if="surchargeData.surDeclrn=='Y'">
									<input type="text" class="text-left form-control input-sm"
										value="Yes" name="surDeclrn">

								</div>
								<div class="col-md-5" ng-if="surchargeData.surDeclrn=='N'">
									<input type="text" class="text-left form-control input-sm"
										value="No" name="surDeclrn">
								</div>



							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Local Charges
									Identification</label>

								<div class="col-md-5" ng-if="surchargeData.locChargeIdfn=='Y'">
									<input type="text" class="text-left form-control input-sm"
										value="Yes" name="locChargeIdfn">

								</div>
								<div class="col-md-5" ng-if="surchargeData.locChargeIdfn=='N'">
									<input type="text" class="text-left form-control input-sm"
										value="No" name="locChargeIdfn">
								</div>




							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Default </label>

								<div class="col-md-5" ng-if="surchargeData.isDefault==true">
									<input type="text" class="text-left form-control input-sm"
										value="Yes" name="isDefault">

								</div>
								<div class="col-md-5" ng-if="surchargeData.isDefault==false">
									<input type="text" class="text-left form-control input-sm"
										value="No" name="isDefault">
								</div>


							</div>
       
        <div class="form-group">
        <label class="col-md-4 control-label">ModifiedBy</label>
        <div class="col-md-5">
<!--          <input type="text" class="text-left form-control input-sm"
          name="modifiedBy" ng-model="surchargeData.modifiedBy:" > -->
           <label class="col-md-12 control-label" style="text-align: left;">{{surchargeData.modifiedBy}}</label>
        </div>
       </div>
        <div class="form-group">
        <label class="col-md-4 control-label">ModifiedDate</label>
        <div class="col-md-5">
<!--          <input type="text" class="text-left form-control input-sm"
          name="modifiedDate" ng-model="surchargeData.modifiedDate" > -->
           <label class="col-md-12 control-label" style="text-align: left;">{{surchargeData.modifiedDate}}</label>
        </div>
       </div>
						</fieldset>
					</div>
				</div>
				<br>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">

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

