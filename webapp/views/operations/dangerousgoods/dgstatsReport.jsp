<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a> Operations </a></li>
				<li><a>DG Statistics</a></li>
				<li><a>Report</a></li>

			</ol>
		</div>
		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection" st-safe-src="rowCollection">

			<div class="panel-body">
				<form class="form-horizontal" name="dgStatsReport" novalidate
					method="POST">
					<div class="row book-widget-row" style="padding-left: 5%;">
						<div class="col-sm-12 col-md-5 col-lg-5">
							<fieldset>
								<div class="form-group ">
									<label class="col-md-5 control-label">YEAR</label>
									<div class="col-md-7">
										<selectivity list="yearList" property="dgstats.year"
											ng-model="dgstats.year" id="year" name="year"
											validation="required" friendly-name="year"
											form-name="dgstatsForm"></selectivity>
									</div>
								</div>
								<div class="form-group ">
									<label class="col-md-5 control-label">MONTH</label>
									<div class="col-md-7">
										<select id="txtmonth" multiple="multiple" name="multiselect[]"
											ng-model="dgstats.monthobj"
											ng-options="option.id as option.text for option in monthList"
											data-dropdownmultiselect>
											<option data-ng-repeat="option in monthList"
												value="{{getOptionId(option)}}"
												ng-selected="isOptionSelected(option)"
												data-ng-bind-template="{{option.text}}"></option>
										</select>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-5 col-lg-5">
							<fieldset>
								<div class="form-group ">
									<label class="col-md-5 control-label">Type</label>
									<div class="col-md-7">
										<div class="radio radio-inline" style="padding-left: 0px;">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng_model="dgstats.sheetcheck"
												ng-disabled="disabled" value="yes" name="sheetcheck"
												ng-change="changeView()" checked="checked"> <i></i>
												Overall
											</label>
										</div>

										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng_model="dgstats.sheetcheck"
												ng-disabled="disabled" value="no" name="sheetcheck"
												ng-change="changeView()" checked="checked"> <i></i>
												User based
											</label>
										</div>
									</div>
								</div>
								<div class="form-group " ng-if="dgstats.sheetcheck =='no'">
									<label class="col-md-5 control-label">DG Users</label>
									<div class="col-md-7">
										<selectivity list="dguserslist" property="dgstats.user"
											ng-model="dgstats.user" id="user" name="user"
											validation="required" friendly-name="user"
											form-name="dgstatsForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>

					<div class="col-md-12" style="padding-left: 45%;padding-top: 1%;">

						<button ng-if="dgstats.sheetcheck =='yes'" class="btn btn-success"
							type="button" ng-click="searchOverall()">
							<i class="fa fa-search"></i> Show
						</button>


						<button class="btn btn-success" ng-if="dgstats.sheetcheck =='no'"
							type="button" ng-click="searchusers()">
							<i class="fa fa-search"></i> Show
						</button>


						<button class="btn btn-info" type="button" class="btn btn-success"
							tooltip="Reset" ng-click="resetButton()">
							<i class="fa fa-undo"></i> Reset
						</button>

					</div>




				</form>
			</div>

			<br>
			<div class="col-md-8" style="text-align: center;"
				ng-if="dgstats.sheetcheck =='yes'">
				<div class="form-group">

					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-12 col-lg-12"
							style="margin-left: 27%; margin-top: 45px;">
							<div id="container"></div>
						</div>
					</div>
				</div>
			</div>

			<div class="col-md-8" style="text-align: center;"
				ng-if="dgstats.sheetcheck !='yes'">
				<div class="form-group">

					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-12 col-lg-12"
							style="margin-left: 27%; margin-top: 45px;">
							<div id="containerUser"></div>
						</div>
					</div>
				</div>
			</div>




		</div>
	</div>
</div>

