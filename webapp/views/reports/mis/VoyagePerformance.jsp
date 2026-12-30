
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
		<%-- <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Utilization</a></li>
				<li><a>Voyage Performance</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<div class="page-header">
				<h4 class="font-set chart-sima font-bold text-center">Voyage Performance (Last 3 months)</h4>
			</div>
				<div class="row book-widget-row">
					<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="form-group">
							<label class="col-md-5 control-label" style="text-align: right;">Vessel</label>
							<div class="col-md-2">
								<selectivity list="lVesselList" property="vesselPerf.vesselId"></selectivity>
							</div>
						</div>
					</div>
				</div>
				&nbsp;&nbsp;
				<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="col-sm-3 text-center"></div>
					<div class="col-sm-6 text-center">
						<div class="form-group text-center">
							<canvas id="voyageInProgressBar" height="105"></canvas>
						</div>
					</div>
				</div>
			</div>
				</div><br>
		</div>
	</div>
</div>
