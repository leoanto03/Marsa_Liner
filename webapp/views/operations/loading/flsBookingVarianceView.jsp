<style>
.subcolor {
	background: #42a5f5 !important;
	color: #fff !important;
}
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Loading</a></li>
				<li><a x-ui-sref="">Loading vs Booking View</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<div class="row">
				<article class="col-sm-12">
					<div class="panel-body">
						<form class="form-horizontal" name="flsSlotVarianceForm"
							novalidate>
							<div class="row">
								<div class="col-lg-12">
									<div class="col-sm-12 col-md-4 col-lg-4">

										<div class="form-group">
											<label class="col-md-5 control-label">Vessel</label>
											<div class="col-md-7">
												<label class="control-label">{{loadingSummaryView.vessel}}</label>
											</div>
										</div>
									</div>
									<div class="col-sm-12 col-md-4 col-lg-4">
										<div class="form-group">
											<label class="col-md-5 control-label">Voyage</label>
											<div class="col-md-7">
												<label class="col-md-15 control-label text-left">{{loadingSummaryView.voyage}}</label>
											</div>
										</div>
									</div>
								</div>
							</div>
							<div class="table-responsive">
								<table style="width: 100%" align=center>
									<tr>
										<td>
											<table bgcolor=white>
												<tr>
													<td>
														<table cellspacing="0" cellpadding="0"
															bordercolor="#808080" border="1" bgcolor="#ffffff">
															<tr class="subcolor">
																<td class="text-center" rowspan=2><span class=bold>S.NO</span></td>
																<td class="text-center" rowspan=2><span class=bold>CUST.</span></td>
																<td class="text-center" rowspan=2><span class=bold>POL</span></td>
																<td class="text-center" rowspan=2><span class=bold>POD</span></td>
																<td class="text-center" rowspan=2><span class=bold>FPOD</span></td>
																<td class="text-center" rowspan=2><span class=bold>SLOT</span></td>
																<td class="text-center" rowspan=2><span class=bold>SUB SLOT</span></td>
																<td class="text-center" rowspan=2><span class=bold>BL NO.</span></td>
<!-- 																<td class="text-center" rowspan=2><span class=bold>CONT. MAPPING</span></td> -->
																<th class="text-center" colspan=19><span
																	class="bold">LOADING</span></th>
																<th colspan=2 class="text-center"><span
																	class="bold">L - TOTAL</span></th>
																<th class="text-center" colspan=19><span
																	class="bold">BOOKING</span></th>
																<th colspan=2 class="text-center"><span
																	class="bold">S - TOTAL</span></th>
																<th class="text-center" colspan=19><span
																	class="bold">DIFFERENCE</span></th>
																<th colspan=2 class="text-center"><span
																	class="bold">V - TOTAL</span></th>
															</tr>
															<tr class="subcolor">
																<!-- LOADING -->
																<td class="text-center padding-both-side-2"><span
																	class="bold">M20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">M40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">D20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">D40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">R20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">R40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">OOG20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">OOG40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">RI20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">RI40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">DI20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">DI40</span></td>
																	
																<td class="text-center padding-both-side-2"><span
																	class="bold">MI20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">MI40</span></td>																	
																
																<td class="text-center padding-both-side-2"><span
																	class="bold">IM5120</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">IM5140</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">FLX20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">FLX40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">WEIGHT</span></td>
																																																			
																<td class="text-center padding-both-side-2"><span
																	class="bold">20's</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">40's</span></td>
																<!-- SLOT MESSAGE -->
																<td class="text-center padding-both-side-2"><span
																	class="bold">M20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">M40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">D20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">D40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">R20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">R40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">OOG20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">OOG40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">RI20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">RI40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">DI20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">DI40</span></td>
																	
																<td class="text-center padding-both-side-2"><span
																	class="bold">MI20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">MI40</span></td>
																																		
																<td class="text-center padding-both-side-2"><span
																	class="bold">IM5120</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">IM5140</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">FLX20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">FLX40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">WEIGHT</span></td>
																																										
																<td class="text-center padding-both-side-2"><span
																	class="bold">20's</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">40's</span></td>
																<!-- SLOT VARIANCE -->
																<td class="text-center padding-both-side-2"><span
																	class="bold">M20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">M40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">D20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">D40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">R20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">R40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">OOG20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">OOG40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">RI20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">RI40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">DI20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">DI40</span></td>
																	
																<td class="text-center padding-both-side-2"><span
																	class="bold">MI20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">MI40</span></td>
																																		
																<td class="text-center padding-both-side-2"><span
																	class="bold">IM5120</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">IM5140</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">FLX20</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">FLX40</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">WEIGHT</span></td>									
																																										
																<td class="text-center padding-both-side-2"><span
																	class="bold">20's</span></td>
																<td class="text-center padding-both-side-2"><span
																	class="bold">40's</span></td>
															</tr>

															<tr data-ng-repeat="objValues in  rows">
																<td class='padding-both-side-2'>{{objValues.sNo}}</td>
																<td class='padding-both-side-2'>{{objValues.cust}}</td>
																<td class='padding-both-side-2'>{{objValues.pol}}</td>
																<td class='padding-both-side-2'>{{objValues.pod}}</td>
																<td class='padding-both-side-2'>{{objValues.fpod}}</td>
																<td class='padding-both-side-2'>{{objValues.slot}}</td>
																<td class='padding-both-side-2'>{{objValues.subSlot}}</td>
																<td class='padding-both-side-2'>{{objValues.blNo}}</td>
<!-- 																<td class='padding-both-side-2'>{{objValues.needContMap}}</td> -->

																<td class='text-right padder' >{{objValues.lm20}}</td>
																<td class='text-right padder' >{{objValues.lm40}}</td>
																<td class='text-right padder' >{{objValues.ld20}}</td>
																<td class='text-right padder' >{{objValues.ld40}}</td>
																<td class='text-right padder' >{{objValues.lr20}}</td>
																<td class='text-right padder' >{{objValues.lr40}}</td>
																<td class='text-right padder' >{{objValues.lo20}}</td>
																<td class='text-right padder' >{{objValues.lo40}}</td>
																<td class='text-right padder' >{{objValues.lri20}}</td>
																<td class='text-right padder' >{{objValues.lri40}}</td>
																<td class='text-right padder' >{{objValues.ldi20}}</td>
																<td class='text-right padder' >{{objValues.ldi40}}</td>
																
																<td class='text-right padder' >{{objValues.lmi20}}</td>
																<td class='text-right padder' >{{objValues.lmi40}}</td>
																																
																<td class='text-right padder' >{{objValues.lim5120}}</td>
																<td class='text-right padder' >{{objValues.lim5140}}</td>
																<td class='text-right padder' >{{objValues.lflexi20}}</td>
																<td class='text-right padder' >{{objValues.lflexi40}}</td>
																<td class='text-right padder' >{{objValues.lweight}}</td>
																																
																<td class='text-right padder' >{{objValues.lt20}}</td>
																<td class='text-right padder' >{{objValues.lt40}}</td>

																<td class='text-right padder' >{{objValues.sm20}}</td>
																<td class='text-right padder' >{{objValues.sm40}}</td>
																<td class='text-right padder' >{{objValues.sd20}}</td>
																<td class='text-right padder' >{{objValues.sd40}}</td>
																<td class='text-right padder' >{{objValues.sr20}}</td>
																<td class='text-right padder' >{{objValues.sr40}}</td>
																<td class='text-right padder' >{{objValues.so20}}</td>
																<td class='text-right padder' >{{objValues.so40}}</td>
																<td class='text-right padder' >{{objValues.sri20}}</td>
																<td class='text-right padder' >{{objValues.sri40}}</td>
																<td class='text-right padder' >{{objValues.sdi20}}</td>
																<td class='text-right padder' >{{objValues.sdi40}}</td>
																
																<td class='text-right padder' >{{objValues.smi20}}</td>
																<td class='text-right padder' >{{objValues.smi40}}</td>
																																
																<td class='text-right padder' >{{objValues.sim5120}}</td>
																<td class='text-right padder' >{{objValues.sim5140}}</td>
																<td class='text-right padder' >{{objValues.sflexi20}}</td>
																<td class='text-right padder' >{{objValues.sflexi40}}</td>	
																<td class='text-right padder' >{{objValues.sweight}}</td>																
																<td class='text-right padder' >{{objValues.st20}}</td>
																<td class='text-right padder' >{{objValues.st40}}</td>

																<td class='text-right padder' >{{objValues.vm20}}</td>
																<td class='text-right padder' >{{objValues.vm40}}</td>
																<td class='text-right padder' >{{objValues.vd20}}</td>
																<td class='text-right padder' >{{objValues.vd40}}</td>
																<td class='text-right padder' >{{objValues.vr20}}</td>
																<td class='text-right padder' >{{objValues.vr40}}</td>
																<td class='text-right padder' >{{objValues.vo20}}</td>
																<td class='text-right padder' >{{objValues.vo40}}</td>
																<td class='text-right padder' >{{objValues.vri20}}</td>
																<td class='text-right padder' >{{objValues.vri40}}</td>
																<td class='text-right padder' >{{objValues.vdi20}}</td>
																<td class='text-right padder' >{{objValues.vdi40}}</td>
																
																<td class='text-right padder' >{{objValues.vmi20}}</td>
																<td class='text-right padder' >{{objValues.vmi40}}</td>
																																
																<td class='text-right padder' >{{objValues.vim5120}}</td>
																<td class='text-right padder' >{{objValues.vim5140}}</td>
																<td class='text-right padder' >{{objValues.vflexi20}}</td>
																<td class='text-right padder' >{{objValues.vflexi40}}</td>	
																<td class='text-right padder' >{{objValues.vweight}}</td>																
																<td class='text-right padder' >{{objValues.vt20}}</td>
																<td class='text-right padder' >{{objValues.vt40}}</td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
								</table>
							</div>
<!-- 							<div class="col-md-5" -->
<!-- 								style="font-size: 14px; padding: 0; color: red;"> -->
<!-- 								<span> Last Variance Refreshed by {{lastRefreshed}} (DXB)</span><br> -->
<!-- 							</div> -->
							<div class="form-actions">
								<div class="row">
								<button class="btn btn-success" type="button"
												tooltip="Export"
												ng-click="loadingvsbookingExport()">Export<a
												id="LoadingvsBooking_varianceExport" stype="display:none"
												href="filePath/Loading_vs_Booking_variance.xlsx"
												download="Loading_vs_Booking_variance.xlsx"></a></button>
									<button class="btn btn-danger"
										data-ng-click="cancelloadingsummary()" type="button">
										<i class="fa fa-arrow-left"></i> Cancel
									</button>
								</div>
							</div>
						</form>
					</div>
				</article>
			</div>
			<!-- </section> -->
		</div>
	</div>
</div>