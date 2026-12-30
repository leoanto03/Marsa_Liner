<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
body {
	padding-top: 50px;
	padding-bottom: 50px;
}

.price-box {
	margin: 0 auto;
	background: #E9E9E9;
	border-radius: 10px;
	padding: 40px 15px;
	width: 500px;
}

.ui-widget-content {
	border: 1px solid #bdc3c7;
	background: #e1e1e1;
	color: #222222;
	margin-top: 4px;
}

.ui-slider .ui-slider-handle {
	position: absolute !important;
	z-index: 2 !important;
	width: 3.2em !important;
	height: 2.2em !important;
	cursor: default !important;
	margin: 0 -20px auto !important;
	text-align: center !important;
	line-height: 30px !important;
	color: #FFFFFF !important;
	font-size: 15px !important;
}

.ui-corner-all {
	/*border-radius: 20px;*/
	
}

.ui-slider-horizontal .ui-slider-handle {
	top: -3em !important;
}

.ui-state-default, .ui-widget-content .ui-state-default {
	background: #393a40 !important;
}

.ui-slider-horizontal .ui-slider-handle {
	margin-left: -0.5em !important;
}

.ui-slider .ui-slider-handle {
	cursor: pointer;
}

.ui-slider a, .ui-slider a:focus {
	cursor: pointer;
	outline: none;
}

.price, .lead p {
	font-weight: 600;
	font-size: 32px;
	display: inline-block;
	line-height: 60px;
}

h4.great {
	background: #00ac98;
	margin: 0 0 55px -60px;
	padding: 7px 15px;
	color: #ffffff;
	font-size: 18px;
	font-weight: 600;
	border-radius: 5px;
	display: inline-block;
	-moz-box-shadow: 2px 4px 5px 0 #ccc;
	-webkit-box-shadow: 2px 4px 5px 0 #ccc;
	box-shadow: 2px 4px 5px 0 #ccc;
}

.price-slider {
	margin-bottom: 70px;
}

.form-pricing {
	background: #ffffff;
	padding: 20px;
	border-radius: 4px;
}

.price-form {
	background: #ffffff;
	margin-bottom: 10px;
	padding: 20px;
	border: 1px solid #eeeeee;
	border-radius: 4px;
}

.form-group {
	margin-bottom: 0;
}

.form-group span.price {
	font-weight: 200;
	display: inline-block;
	color: #7f8c8d;
	font-size: 14px;
}

.help-text {
	display: block;
	margin-top: 32px;
	margin-bottom: 10px;
	color: #737373;
	position: absolute;
	font-weight: 200;
	text-align: right;
	width: 188px;
}

.price-form label {
	font-weight: 200;
	font-size: 21px;
}

.ui-slider-range-min {
	background: #2980b9;
}

.ui-slider-label-inner {
	border-left: 10px solid transparent;
	border-right: 10px solid transparent;
	border-top: 10px solid #393a40;
	display: block;
	left: 50%;
	margin-left: -10px;
	position: absolute;
	top: 100%;
	z-index: 99;
}
</style>
<input type="hidden" value="${form_code}" id="form_code_id">
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel panel-default panel-default-list">
			<%@include file="/views/layout/panel-header-form.jsp"%>
		</div>

		<div class="panel-body">
			<form name="bunkerConsumptionForm" class="form-horizontal" novalidate>
				<div class="col-sm-12 col-md-12 col-lg-12">
					
						<div class="col-sm-3 col-md-3 col-lg-3">
						<div class=" form-group">
							<label class="col-md-4 control-label ">VESSEL</label>
							<div class="col-md-8  ">
								<selectivity list="vesselList"
										property="bunkerConsumption.vesselId" id="vesselId"></selectivity>
									 
							</div>
						</div>
					</div>
					
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label"> From Date </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validFromDate">

										<input type="text" class="form-control input-sm   text-left"
											style="background: white" name="validFrom" id="validFrom"
											ng-model="bunkerConsumption.validFrom"
											placeholder='dd/mm/yyyy' nextvalue="validToDate" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>

						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label"> To Date </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">

										<input type="text" class="form-control input-sm   text-left"
											style="background: white" name="validToDate" id="validTo"
											ng-model="bunkerConsumption.validTo" placeholder='dd/mm/yyyy'
											nextvalue=search /> <span class="input-group-addon add-on">
											<span class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
				 
					<div class="col-sm-3 col-md-3 col-lg-3">
						<div class=" form-group">
							<label class="col-md-4 control-label ">Event
									Groups</label>
							<div class="col-md-8  ">
								<select class="form-control input-sm"
										ng-model="bunkerConsumption.eventGroup"
										ng-options="yr.id as yr.text for yr in eventGroupList"
										name="eventGroup">
										<option value="All">All</option>
									</select>
							</div>
						</div>
					</div>
				</div>
				<div class="col-sm-12 col-md-12 col-lg-12">
					<div class="col-sm-3 col-md-3 col-lg-3">
						<div class=" form-group">
							<label class="col-md-4 control-label ">Wind</label>
							<div class="col-md-8  ">
								<select class="form-control input-sm"
										ng-model="bunkerConsumption.wind"
										ng-options="yr.id as yr.text for yr in eventGroupList"
										name="wind">
										<option value="All">All</option>
									</select>
							</div>
						</div>
					</div>
					
					<div class="col-sm-3 col-md-3 col-lg-3">
						<div class=" form-group">
							<label class="col-md-4 control-label ">Leg
									Duration</label>
							<div class="col-md-8  ">
								<select class="form-control input-sm"
										ng-model="bunkerConsumption.legDuration"
										ng-options="yr.id as yr.text for yr in eventGroupList"
										name="legDuration">
										<option value="All">All</option>
									</select>
							</div>
						</div>
					</div>
					
					<div class="col-sm-3 col-md-3 col-lg-3">
						<div class=" form-group">
							<label class="col-md-4 control-label ">Rep.
									Interval</label>
							<div class="col-md-8  ">
								<select class="form-control input-sm"
										ng-model="bunkerConsumption.repInterval"
										ng-options="yr.id as yr.text for yr in eventGroupList"
										name="repInterval">
										<option value="All">All</option>
									</select>
							</div>
						</div>
					</div>
					
					<div class="col-sm-3 col-md-3 col-lg-3">
						<div class=" form-group">
							<label class="col-md-4 control-label ">Load</label>
							<div class="col-md-8  ">
								<select class="form-control input-sm"
										ng-model="bunkerConsumption.load"
										ng-options="yr.id as yr.text for yr in eventGroupList"
										name="load">
										<option value="All">All</option>
									</select>
							</div>
						</div>
					</div>
				</div>
				<div class="col-sm-12 col-md-12 col-lg-12">
				 
				 <div class="col-sm-3 col-md-3 col-lg-3">
						<div class=" form-group">
							<label class="col-md-4 control-label ">ME
									Perfoemance Code</label>
							<div class="col-md-8  ">
								<select class="form-control input-sm"
										ng-model="bunkerConsumption.mePerformanceCode"
										ng-options="yr.id as yr.text for yr in eventGroupList"
										name="mePerformanceCode">
										<option value="All">All</option>
									</select>
							</div>
						</div>
					</div>
					
					<div class="col-sm-3 col-md-3 col-lg-3">
						<div class=" form-group">
							<label class="col-md-4 control-label ">Shift
									Generator</label>
							<div class="col-md-8  ">
								<select class="form-control input-sm"
										ng-model="bunkerConsumption.shiftGenerator"
										ng-options="yr.id as yr.text for yr in eventGroupList"
										name="shiftGenerator">
										<option value="All">All</option>
									</select>
							</div>
						</div>
					</div>
					
					<div class="col-sm-3 col-md-3 col-lg-3">
						<div class=" form-group">
							<label class="col-md-4 control-label ">Chart
									Parameter</label>
							<div class="col-md-8  ">
								<select class="form-control input-sm"
										ng-model="bunkerConsumption.chartParameter"
										ng-options="yr.id as yr.text for yr in eventGroupList"
										name="chartParameter">
										<option value="All">All</option>
									</select>
							</div>
						</div>
					</div>

				</div>
				<div class="col-sm-12 col-md-12 col-lg-12">
					<div class="col-sm-3 col-md-3 col-lg-3">
						<div class=" form-group">
							<label class="col-md-4 control-label ">Performance
								Speed</label>
							<div class="col-md-8  ">
								<div   id="slider1"></div>
							</div>
						</div>
					</div>

					<div class="col-sm-3 col-md-3 col-lg-3">
						<div class=" form-group">
							<label class="col-md-4 control-label ">MCR %</label>
							<div class="col-md-8  ">
								<div   id="slider2"></div>
							</div>
						</div>
					</div>
					
					<div class="col-sm-3 col-md-3 col-lg-3">
						<div class=" form-group">
							<label class="col-md-4 control-label ">Mean Draft</label>
							<div class="col-md-8  ">
								<div   id="slider3"></div>
							</div>
						</div>
					</div>
					
					<div class="col-sm-3 col-md-3 col-lg-3">
						<div class=" form-group">
							<label class="col-md-4 control-label ">trim</label>
							<div class="col-md-8  ">
								<div   id="slider4"></div>
							</div>
						</div>
					</div>
				</div>
					<div class="col-sm-12 col-md-12 col-lg-12"></div>
					<div class="col-sm-12 col-md-6 col-lg-6">
						<div class="form-group ">
							<div class="col-md-4">
								<button class="btn btn-success" type="button"
									ng-click="fetchbunkerConsumtion(bunkerConsumption)"  style="margin-left: 591px;">Show</button>
							</div>
						</div>
					</div>

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-1 col-lg-1"></div>
					<div class="col-sm-12 col-md-7 col-lg-7">
						<div id="bunkerRate"
							style="width: 1000px; height: 500px; margin: 2 auto"></div>
					</div>
					<div class="col-sm-12 col-md-1 col-lg-1"></div>
				</div>

			</form>
		</div>

	</div>
</div>



