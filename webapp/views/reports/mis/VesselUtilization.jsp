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
  
   left:0px !important;
   top:0% !important
  
}

.cg-busy-default-sign {
	border-radius: 7px !important;
	border-width: 1px !important;
	margin-left:46%  !important;
 margin-top:20%  !important;
}

 
</style>

<div class="wrapper-md "  >

	<div class="panel panel-default panel-default-form">
	
	
		<div class="panel-heading panel-heading-form font-bold">
			<%-- <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Utilization</a></li>
				<li><a>Vessel Utilization</a></li>
			</ol>
		</div>
		
		<div class="panel-body">
			<marquee style="color: #FF4500; font-weight: 400;"
				onmouseover="this.stop();" onmouseout="this.start();"
				scrolldelay="80">
				<span class="animateClass">Note :- Included Allocation based
					Utilization, Individual Port Efficiency and Port Contribution.</span>
			</marquee>
			<div class="page-header">
				<h4 class="font-set chart-sima font-bold text-center">
					Vessel Utilization - TEUS Based - In Percentage <span
						style="font-size: small;">(Last 12 voyages)</span>
				</h4>
			</div>
			<div class="row book-widget-row">
				<div class="col-md-12 col-lg-12 col-sm-12">
					<div class="form-group">
						<div class="col-sm-3 col-md-3 col-lg-3">
							<div class="form-group">
								<label class="col-md-5 control-label" style="text-align: right;">Sector</label>
								<div class="col-md-5">
									<selectivity list="lsectorList" property="vesselUtil.sectorId"></selectivity>
								</div>
							</div>
						</div>
						<div class="col-sm-3 col-md-3 col-lg-3">
							<!-- <div class="form-group">
								<label class="col-md-5 control-label" style="text-align: right;">Vessel</label>
								<div class="col-md-5">
									<selectivity list="lVesselList" property="vesselUtil.vesselId"></selectivity>
								</div>
							</div> -->
							<div class="form-group">
                         <label class="col-md-5 control-label" style="text-align: right;">Vessel</label>
                          <div class="col-md-5">
                          <select id="ves_id" multiple="multiple" name="vessel"
										ng-model="vesselUtil.vesselli"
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
							<!-- <div class="form-group">
								<label class="col-md-5 control-label" style="text-align: right;">Voyage</label>
								<div class="col-md-5">
									<selectivity list="lVoyageList" property="vesselUtil.voyageId"></selectivity>
								</div>
							</div> -->
							<div class="form-group">
                         <label class="col-md-5 control-label" style="text-align: right;">Voyage</label>
                          <div class="col-md-5">
                          <select id="voy_id" multiple="multiple" name="voyage"
										ng-model="vesselUtil.voyageli"
										ng-options="option.text for option in lVoyageListNew"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in lVoyageListNew"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.voyage}}"></option>
									</select>
                         </div>
                        </div>
						</div>
						<div class="col-sm-3 col-md-3 col-lg-3">
							<!-- <div class="form-group">
								<label class="col-md-5 control-label" style="text-align: right;">Slot</label>
								<div class="col-md-5">
									<selectivity list="lslotList" property="vesselUtil.slotId"></selectivity>
								</div>
							</div> -->
							<div class="form-group">
                         <label class="col-md-5 control-label" style="text-align: right;">Slot</label>
                          <div class="col-md-5">
                          <select id="slot_id" multiple="multiple" name="slot"
										ng-model="vesselUtil.slotl"
										ng-options="option.text for option in lslotListNew"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in lslotListNew"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.slotId}}"></option>
									</select>
                         </div>
                        </div>
						</div>
						<div class="col-sm-1 col-md-1 col-lg-1">
							
						</div>
					</div>
					
					<br>
					<br>
					<div class="row">
					<div class="col-md-12 col-lg-12 col-sm-12">
					<div class="col-sm-2 col-md-2 col-lg-2">
							<div class="form-group">
							</div>
							</div>
						<div class="col-sm-1 col-md-1 col-lg-1">
							<div class="form-group">
				<div id="VUExport"></div>
					<button id="VUExport" class="btn btn-primary"
						style="display: block; margin: auto;"
						data-ng-click="exportExcel();" type="button">
						<i class="fa fa-print"></i> Export Excel
					</button>
					</div>
					</div>
					<div class="col-sm-1 col-md-1 col-lg-1">
							<div class="form-group">
					
					</div>
					</div>
					<div class="col-sm-1 col-md-1 col-lg-1">
							<div class="form-group">
					<button id="VUExport1" class="btn btn-primary"
						style="display: block; margin: auto;"
						data-ng-click="submit(vesselUtil);" type="button">
						 Submit
					</button>
					</div>
					</div>
					<div class="col-sm-1 col-md-1 col-lg-1">
							<div class="form-group">
					
					</div>
					</div>
					<div class="col-sm-1 col-md-1 col-lg-1">
							<div class="form-group">
				
					<button id="VUExport" class="btn btn-primary"
						style="display: block; margin: auto;"
						data-ng-click="utilizationExportExcel();" type="button">
						<i class="fa fa-file-excel-o"></i>  Utilization w/ROB


					</button>
					</div>
					</div>
					<div class="col-sm-1 col-md-1 col-lg-1">
							<div class="form-group">
					
					</div>
					</div>
					<div class="col-sm-1 col-md-1 col-lg-1">
							<div class="form-group">
				
					<button id="VUExport" class="btn btn-primary"
						style="display: block; margin: auto;"
						data-ng-click="performaExportExcel();" type="button">
						<i class="fa fa-file-excel-o"></i>  PROFORMA RVC


					</button>
					</div>
					</div>
					<div class="col-sm-2 col-md-2 col-lg-2">
							<div class="form-group">
							</div>
							</div>
					</div>
					</div>
					
					<!-- 				<a id="VUExport" href={{$scope.excelExport}} -->
					<!-- 							download={{$scope.excelExportFileName}}></a> -->
					<div class="col-md-12 col-lg-12 col-sm-12">
						<div class="col-sm-6 text-center">
							<div class="form-group text-center">
								<canvas id="vesselUtilInProgressBar" height="150"></canvas>
							</div>
						</div>
						<div class="col-sm-6 text-center">
							<div class="form-group text-center">
								<canvas id="portUtilInProgressBar" height="150"></canvas>
							</div>
						</div>
					</div>
				</div>
				<div class="row">
					<div class="col-xs-12">
						<div id="jqgrid">
							<table id="vesselUtilGrid"></table>
						</div>
					</div>
				</div>
			</div>
			<br>
			<!-- 						<marquee style="color: #FF4500;font-weight: 400;" onmouseover="this.stop();" onmouseout="this.start();"  scrolldelay="80"><span class="animateClass">Note :- Calculations used for Port efficiency/Contribution/ Teus % and Weigt% .</span></marquee> -->
			<div class="col-md-12">
				<div class="col-md-6"
					style="font-size: 14px; padding: 0;">
					<br><br>
					<span style=" color: #FF4500;"> Note* - Calculations are based on voyage,port,port sequence,slot and pre. voyage </span><br>
					<span> TEUS = <span style=" color: blue;">Total no. teus loaded at port+ ROB teus for
						the port</span></span> <br>
						<span>
						Teus % = <span style=" color: blue;">(TEUS / Total TEUS of voyage) * 100</span>
						</span><br>
						<span>
						Weight = <span style=" color: blue;">Total no. weight loaded at port + ROB weight for the port</span>
						</span><br>
						<span>
						Weight % = <span style=" color: blue;">(Weight / Total Weight of voyage)* 100</span>
						</span><br>
						<span>
						Empty Available Space= <span style=" color: blue;">VesselCapacity - (TEUS - Approved TEUS)</span>
						</span><br>
						<span>
						Port Contribution = <span style=" color: blue;">(Approved TEUS / Total TEUS of voyage) * 100</span>
						</span><br>
						<span>
						Port Efficiency = <span style=" color: blue;">(TEUS/Empty Available Space) * 100</span>
						</span><br>
						<span>
						Utilized(TEUs) = <span style=" color: blue;">(Sum of individual port teus / No. of ports)(rounded off)</span>
						</span><br>
						<span>
						Utilized(Weight) = <span style=" color: blue;">(Sum of individual port weight / No. of ports)(rounded off)</span>
						</span><br><br>
				</div>
			</div>
		</div>
	</div>
</div>
<div  class="LoadingIndicator" >
  <div id="loading-bar-spinner" style="">
  <div class="cg-busy-default-sign" style="">
  <div class="cg-busy-default-spinner">
  <div class="bar1"></div>
  <div class="bar2"></div>
  <div class="bar3"></div>
  <div class="bar4"></div>
  <div class="bar5"></div>
  <div class="bar6"></div>
  <div class="bar7"></div>
  <div class="bar8"></div>
  <div class="bar9"></div>
  <div class="bar10"></div>
  <div class="bar11"></div>
  <div class="bar12"></div>
  </div><div class="cg-busy-default-text ng-binding">Loading...</div></div></div>
  </div>

	
