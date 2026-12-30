<style>
.animateClass {
	width: 100px;
	height: 100px;
	animation-name: example;
	-webkit-animation: example 20s infinite; /* Chrome, Safari, Opera */
	animation-duration: example 20s infinite;
}

@
-webkit-keyframes  example { 0% {
	color: red;
}

50%
{
color










:





 





blue










;
}
100%
{
color










:





 





green










;
}
}
#loading-bar-spinner {
	pointer-events: all;
	border: none;
	width: 100%;
	height: 100%;
	cursor: wait;
	background-color: rgba(0, 0, 0, 0.6);
	left: 0px !important;
	top: 0% !important
}

.cg-busy-default-sign {
	border-radius: 7px !important;
	border-width: 1px !important;
	margin-left: 46% !important;
	margin-top: 20% !important;
}
</style>

<div class="wrapper-md ">

	<div class="panel panel-default panel-default-form">


		<div class="panel-heading panel-heading-form font-bold">
			<%-- <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Finance</a></li>
				<li><a>Transaction</a></li>
				<li><a>Revenue Report</a></li>
			</ol>
		</div>

		<div class="panel-body">

			<div class="row book-widget-row">
				<div class="col-md-12 col-lg-12 col-sm-12">
					<div class="form-group">
						<div class="col-sm-3 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="col-md-5 control-label" style="text-align: right;">Sector</label>
								<div class="col-md-5">
									<selectivity list="lsectorList"
										property="revenueReport.sectorId"></selectivity>
								</div>
							</div>
						</div>
						<div class="col-sm-3 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="col-md-5 control-label" style="text-align: right;">Vessel</label>
								<div class="col-md-5">
									<select id="ves_id" multiple="multiple" name="vessel"
										ng-model="revenueReport.vesselli"
										ng-options="option.text for option in lVesselListNew"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in lVesselListNew"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.vessel}}"></option>
									</select>
								</div>
							</div>
						</div>
						<div class="col-sm-3 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="col-md-5 control-label" style="text-align: right;">Voyage</label>
								<div class="col-md-5">
									<select id="voy_id" multiple="multiple" name="voyage"
										ng-model="revenueReport.voyageli"
										ng-options="option.text for option in lVoyageListNew"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in lVoyageListNew"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.voyage}}"></option>
									</select>
								</div>
							</div>
						</div>

					</div>
					<br> <br>
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
								<security:authorize access="hasRole('${form_code}_${export}')">
									<button class="btn btn-primary" ng-click="exportExcel()"
										ng-disabled="isExportingData">Export Excel</button>
								</security:authorize>
								<button class="btn btn-info" type="reset" id="reset"
									ng-click="resetFM()" ng-model="cancel">
									<i class="fa fa-undo"></i> Reset
								</button>
							</div>
						</div>
					</div>
					<div class="excel"></div>
				</div>
			</div>
			<br>
		</div>
	</div>
</div>


