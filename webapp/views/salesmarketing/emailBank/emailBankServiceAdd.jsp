<div class="bg-light lter b-b wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
		<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb padding-left-0">
				<li><a> Sales And Marketing </a></li>
				<li><a>Customer Service Department</a></li>
				<li><a>Email Bank Service</a></li>
			</ol> -->
		</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default">
		<div class="panel-heading font-bold">Email Bank Service</div>
		<div class="panel-body form-horizontal">
			<div class="row book-widget-row">
			
			<div class="col-sm-12 col-md-4 col-lg-6">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Type Of Emails</label>
							<div class="col-md-6">
								<selectivity list="typeEmailsList" property="emailService.typeofMails" id="typeofMails_id" ng-model="emailService.typeofMails"></selectivity>
								   
							</div>
						</div>
						<div class="form-group" ng-if="emailService.typeofMails == 'service'">
						    <label class="col-md-5 control-label">Service</label>
						    <div class="col-md-6">
						        <selectivity list="sectorList" property="emailService.serviceCode" id="service_id" ng-model="emailService.serviceCode"></selectivity>
						    </div>
						</div>
						
						<div ng-if="emailService.typeofMails == 'country'">
						    <div class="form-group">
						        <label class="col-md-5 control-label">Country</label>
						        <div class="col-md-6">
						            <selectivity list="countryList" property="emailService.countryCode" id="country_id" ng-model="emailService.countryCode"></selectivity>
						        </div>
						    </div>
						    <div class="form-group">
						        <label class="col-md-5 control-label">Service</label>
						        <div class="col-md-6">
						            <selectivity list="sectorList" property="emailService.serviceCode" id="service_id_country" ng-model="emailService.serviceCode"></selectivity>
						        </div>
						    </div>
						</div>
						<div class="form-group"ng-if="emailService.typeofMails== 'customer'" >
							<label class="col-md-5 control-label">Customer</label>
							<div class="col-md-6">
								<selectivity list="mloList" property="emailService.serviceCode" id="service_id" ng-model="emailService.serviceCode"></selectivity>
								   
							</div>
						</div>
						<div class="form-group"ng-if="emailService.typeofMails== 'port'" >
							<label class="col-md-5 control-label">Port</label>
							<div class="col-md-6">
								<selectivity list="portList" property="emailService.serviceCode" id="service_id" ng-model="emailService.serviceCode"></selectivity>
								   
							</div>
						</div>
					</fieldset>
				</div>
			
				<div class="col-sm-12 col-md-4 col-lg-6">
								<fieldset>
							<div class="form-group">
								<label class="col-md-3 control-label">Email</label>
								<div class="col-md-6">
									<textarea type="text" rows="4" data-ng-model="emailService.emailId" class="form-control input-sm ng-pristine ng-valid ng-touched"></textarea>
								</div>
							</div>
						</fieldset>
				</div>
			</div>
			<div align="center">
				<div class="row panel-body">
					<div class="col-md-12 ">
						<button class="btn btn-success" type="button"
							data-ng-click="save()">
							<i class="fa fa-save"></i> Save
						</button>
						<button class="btn btn-danger" type="button"
							data-ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>
				</div>
			</div>
		</div>
	</div>
	
</div>
