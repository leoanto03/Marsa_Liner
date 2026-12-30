<style>

@media print {
    #LoadingSummaryDetails{
    	  border: 1px solid black !important;
    }
    }
.custom-color-1 .table-striped>tbody>tr>td,
.custom-color-1 .table-striped>tfoot>tr>th
 {
border: 1px solid #000;
border-bottom: 1px solid #000;
color: #1a1a1a;
}

.custom-color-1 .table-striped>thead>tr>th
{
border: 1px solid #000;
color: #fff;
border-bottom: 1px solid #000;
border-left: 1px solid #000;
border-top: black;
}
.table>tbody>tr>td, .table>tfoot>tr>td {
    padding: 4px 10px;
    font-size: 11px;
}
.table>thead>tr>th {
    padding: 0px 10px 0px 10px;
    font-size: 13px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Loading</a></li>
				<li><a x-ui-sref="app.operations.loading.loadingsummary">Loading 
						Summary</a></li>
				<li><a x-ui-sref="">Final Loading Summary History View</a></li>
			</ol>
		</div>
		<div class="panel-body">

			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">

						<div class="panel-body" id="flsSubmit">
							<form class="form-horizontal" name="finalloadingSummaryViewForm"
								novalidate>
								<div class="row">
									<div class="col-sm-12">
	    								 <div class="col-lg-4 col-sm-4 col-md-4">

											<div class="form-group">
												<label class="col-md-5 control-label">Vessel</label>
												<div class="col-md-7">
													<label class="control-label">{{finalloadingSummaryView.vessel}}</label>
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-5 control-label">Activity</label>
												<div class="col-md-7">
													<label class="control-label">{{finalloadingSummaryView.activity}}</label>
												</div>
											</div>


										</div>
									<div class="col-lg-4 col-sm-4 col-md-4">

											<div class="form-group">
												<label class="col-md-5 control-label">Voyage</label>
												<div class="col-md-7">
													<label class="control-label text-left">{{finalloadingSummaryView.voyage}}</label>
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-5 control-label">Vessel Operator</label>
												<div class="col-md-7">
													<label class=" control-label">{{finalloadingSummaryView.vesseloperator}}</label>
												</div>
											</div>


										</div>
										<div class="col-lg-4 col-sm-4 col-md-4">

											<div class="form-group">
												<label class="col-md-5 control-label">Service</label>
												<div class="col-md-7">
													<label class="control-label text-left">{{finalloadingSummaryView.service}}</label>
												</div>
											</div>
											<div class="form-group">
												<label class="col-md-5 control-label">Company Location</label>
												<div class="col-md-7">
													<label class="control-label">{{finalloadingSummaryView.companyLocation}}</label>
												</div>
											</div>


										</div>
										
									</div>
								</div>
								<div class="row">
								<div
											class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
											<div class="widget-body no-padding ">

												<div class="table-responsive ">
													<div id="LoadingSummaryDetails">
														<table border=1 cellspacing=0 cellpadding=0
															bordercolor="#808080"
															class="table table-striped table-bordered table-hover dataTable no-footer">
															<thead class="dataTables-Main-Head">
								
															<tr>
															<th class="width_7" rowspan="2">POL</th>
																<th class="width_7" rowspan="2">POD</th>
																<th class="width_7" rowspan="2">FPOD</th>
																<th class="width_7" rowspan="2">MLO</th>
																<th class="width_7" rowspan="2">STACK</th>
																<th class="width_7" rowspan="2">SLOT ACCOUNT</th>
																<th class="width_7 text-center" colspan="12">No of
																	Containers</th>
																<th class="width_7 text-center" colspan="3">Total</th>
																<th class="width_7" rowspan="2">Weight</th>
																<th class="width_7" rowspan="2">MH40</th>
																<th class="width_7" rowspan="2">DH40</th>
																<th class="width_7" rowspan="2">RH40</th>
																<th class="width_7" rowspan="2">DI20</th>
																<th class="width_7" rowspan="2">DI40</th>
																
																<th class="width_7" rowspan="2">DI45</th>
																
																<th class="width_7" rowspan="2">MI20</th>
																<th class="width_7" rowspan="2">MI40</th>
																
																<th class="width_7" rowspan="2">ODO20</th>
																<th class="width_7" rowspan="2">ODO40</th>
																<th class="width_7" rowspan="2">OOGI20</th>
																<th class="width_7" rowspan="2">OOGI40</th>
																
																<th class="width_7" rowspan="2">FLEXI-20</th>
																<th class="width_7" rowspan="2">FLEXI-40</th>
																<th class="width_7" rowspan="2">IMC0-20</th>
																<th class="width_7" rowspan="2">IMC0-40</th>
																<th class="width_7" rowspan="2">OOG SL</th>
																<th class="width_7" rowspan="2">REMARKS</th>
																<th class="width_7" rowspan="2">Modified By</th>
																<th class="width_7" rowspan="2">Approved By</th>
																<th class="width_7" rowspan="2">Unlock By</th>
																<th class="width_7" rowspan="2">Loading Id</th>


															</tr>
															<tr>
																<th class="width_1">M20</th>
																<th class="width_1">M40</th>
																<th class="width_1">M45</th>
																<th class="width_1">D20</th>
																<th class="width_1">D40</th>
																<th class="width_1">D45</th>
																<th class="width_1">R20</th>
																<th class="width_1">R40</th>
																<th class="width_1">OOG20</th>
																<th class="width_1">OOG40</th>
																<th class="width_1">RI20</th>
																<th class="width_1">RI40</th>
																<th class="width_1">20'S</th>
																<th class="width_1">40'S</th>
																<th class="width_1">Total Teus</th>

															</tr>
														</thead>
														<tbody id="viewLoadingSummary">
														</tbody>
													</table>
												</div>
											</div>
										</div>
									</div>
								</div>
								
								<div class="form-actions">
									<div class="row">
										<!-- <button class="btn btn-success" class="printsa"
											data-ng-click="printfloadingsummary()" type="button">
											<i class="fa fa-print"></i> Print
										</button>
										<button id="exportXl" class="btn btn-success"
											data-ng-click="Exportfloadingsummary(finalloadingSummaryView,rows,subTotalRow.subTotalRowValues[0])"
											type="button">
											<i class="fa fa-print"></i> Export
										</button> -->

										<button class="btn btn-danger"
											data-ng-click="cancelfls()" type="button">
											<i class="fa fa-close"></i> Back To List
										</button>
									</div>
								</div>
							</form>
						</div>
						
						
					</article>
				</div>
			</section>
		</div>
	</div>
</div>
