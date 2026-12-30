<div class="bg-light lter b-b wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
		<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb padding-left-0">
				<li><a>Reports</a></li>
				<li><a x-ui-sref="app.reports.csr">TRANSASIA VOL TREND</a></li>
			</ol> -->
		</div>
	</div>
</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default">
		<section widget-grid id="widget-grid" style="padding-top: 15px;">
		<div class="col-sm-12 col-md-4 col-lg-4">
			<div class="form-group">
            <label class="col-md-3 control-label  vessel-text">Customer</label>
            <div class="col-md-6" ">
	            <selectivity list="companyList" property="transasia.companyId" id="company_id"></selectivity>
            </div>
           </div>
           </div>
		
		<div align="center">
				<div class="row panel-body">
					<div class="col-md-12 ">
						<button class="btn btn-success" type="button"
							data-ng-click="getTransasiaVolTrend();">
							<i class="fa fa-search"></i> Search
						</button>
					</div>
				</div>
			</div>
		
			<div class="row" align="center">
				<div class="col-md-12">
					<div class="panel panel-default" st-table="displayedCollection"
						st-safe-src="rowCollection">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_10">SLOT</th>
										<th class="width_10"
											data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="oelObj in dataCollection">{{oelObj.year}}</th>
										<th class="width_20">GROWTH RATE</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body transasiaVol">
									<tr>
										<th>OEL</th>
										<td class="width_10"
											data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="oelObj in dataCollection">{{oelObj.oel}}</td>
										<td class="width_10">{{oelGrowthRate}}</td>
									</tr>
									<tr>
										<th>MARSALINER</th>
										<td class="width_10"
											data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="ssfObj in dataCollection">{{ssfObj.ssf}}</td>
										<td class="width_10">{{ssfGrowthRate}}</td>
									</tr>
									<tr>
										<th>TOTAL</th>
										<td class="width_10"
											data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="ssfObj in dataCollection">{{ssfObj.total}}</td>
									</tr>
								</tbody>
							</table>
						</div>
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer width_50 pull-left m-t-lg">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_30">SHARING PATTERN</th>
										<th colspan="2"></th>
									</tr>
									<tr>
										<th>YEAR</th>
										<th>{{prevYear}}</th>
										<th>{{lastYear}}</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body transasiaVol">
									<tr>
										<th>OEL%</th>
										<td>{{oelPrevShare}}</td>
										<td>{{oelLastShare}}</td>
									</tr>
									<tr>
										<th>SSf%</th>
										<td>{{ssfPrevShare}}</td>
										<td>{{ssfLastShare}}</td>
									</tr>
								</tbody>
							</table>

						</div>
					</div>
				</div>
			</div>
		</section>
	</div>
</div>