<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Pricing</a></li>
				<li><a x-ui-sref="app.master.vessel">Reports</a></li>
				<li><a x-ui-sref="app.salesmarketing.bookingsummary.search">Provisional
						Voyage Revenue</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">Vessel</label>
								<div class="col-md-7 inputGroupContainer">
									<selectivity list="vesselList"
										property="bookingSummary.vesselId" id="vesselId"></selectivity>
								</div>
							</div>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">POL</label>
								<div class="col-md-7 inputGroupContainer">
									<select ng-model="bookingSummary.polMultiSelectList"
										multiple="multiple" id="pol" name="pol"
										ng-options="option for option in polList"></select>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label  text-left">Voyage</label>
								<div class="col-md-7 inputGroupContainer">
									<selectivity list="voyageList"
										property="bookingSummary.voyageNo" id="voyageNo"></selectivity>
								</div>
							</div>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label  text-left">POD</label>
								<div class="col-md-7 inputGroupContainer">
									<select ng-model="bookingSummary.podMultiSelectList"
										multiple="multiple" id="pod" name="pod"
										ng-options="option for option in podList"></select>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">FPOD</label>
								<div class="col-md-7 inputGroupContainer">
									<select ng-model="bookingSummary.fpodMultiSelectList"
										multiple="multiple" id="fpod" name="fpod"
										ng-options="option.id as option.text for option in fpodList"></select>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-md-12 col-md-4 col-lg-4 "></div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<%-- <security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="button" tooltip="Search"
									ng-click="search(freightReport)">
									<i class="fa fa-search"></i> Search
								</button>
							</security:authorize> --%>
							<button id="exportXl" class="btn btn-primary" type="button"
								class="btn btn-success" ng-click="excel(bookingSummary)">
								<i class="fa fa-export"></i> Export Excel
							</button>
							<button class="btn btn-info" type="button"
								class="btn btn-success" tooltip="Reset" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
