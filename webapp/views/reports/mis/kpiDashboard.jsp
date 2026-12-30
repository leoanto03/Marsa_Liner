<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
 <style>
 #prodButton { 
		    box-shadow: 0px 2px 3px #000000b8;
		    font-weight: 600;
 		    padding: 3px;
		    background-color: #fbbc05;
		    border: 1px solid #fbbc05;
		    border-radius: 4px;
		    cursor: pointer;
        } 
        
   #sailButton { 
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #34A853;
		    border: 1px solid #34A853;
		    border-radius: 4px;
		    cursor: pointer;
        } 
        
  #idlePostButton { 
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #4285F4;
		    border: 1px solid #4285F4;
		    border-radius: 4px;
		    cursor: pointer;
        }
        
  #portStayButton { 
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #4bf1e2;
		    border: 1px solid #4bf1e2;
		    border-radius: 4px;
		    cursor: pointer;
        } 
        
 #birthStayButton { 
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #c64bf1;
		    border: 1px solid #c64bf1;
		    border-radius: 4px;
		    cursor: pointer;
        } 
        
 #teusButton { 
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #ffcc83;
		    border: 1px solid #ffcc83;
		    border-radius: 4px;
		    cursor: pointer;
        }
        
  #prodbackButton {
                position: absolute;
			    bottom: 13px;
			    right: 50px;
			    font-weight: 600;
			    padding: 5px 30px;
			    background-color: #ff3d3d;
			    border: 1px solid #ff3d3d;
			    border-radius: 4px;
			    color: white;
			    cursor: pointer;
        }
        
   #sailbackButton {
                position: absolute;
			    bottom: 13px;
			    right: 50px;
			    font-weight: 600;
			    padding: 5px 30px;
			    background-color: #ff3d3d;
			    border: 1px solid #ff3d3d;
			    border-radius: 4px;
			    color: white;
			    cursor: pointer;
        } 
        
 #idlePostbackButton {
                position: absolute;
			    bottom: 13px;
			    right: 50px;
			    font-weight: 600;
			    padding: 5px 30px;
			    background-color: #ff3d3d;
			    border: 1px solid #ff3d3d;
			    border-radius: 4px;
			    color: white;
			    cursor: pointer;
        }
        
  #portStaybackButton {
                position: absolute;
			    bottom: 13px;
			    right: 50px;
			    font-weight: 600;
			    padding: 5px 30px;
			    background-color: #ff3d3d;
			    border: 1px solid #ff3d3d;
			    border-radius: 4px;
			    color: white;
			    cursor: pointer;
        } 
        
   #birthStayBackButton {
                position: absolute;
			    bottom: 13px;
			    right: 50px;
			    font-weight: 600;
			    padding: 5px 30px;
			    background-color: #ff3d3d;
			    border: 1px solid #ff3d3d;
			    border-radius: 4px;
			    color: white;
			    cursor: pointer;
        } 
  #teusBackButton {
                position: absolute;
			    bottom: 13px;
			    right: 50px;
			    font-weight: 600;
			    padding: 5px 30px;
			    background-color: #ff3d3d;
			    border: 1px solid #ff3d3d;
			    border-radius: 4px;
			    color: white;
			    cursor: pointer;
        }    
  .ngdialog.ngdialog-theme-default .ngdialog-content {
    background: white !important;
    font-size: 12px;
    width: 65% !important;
}
 </style>
 
 
 <div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold" style="text-align: center;
		     background-color:   !important;color: white;">
			<ol class="breadcrumb inline-block padding-left-10">
				<li style="font-size: 20px;"><a>Bunker Consumptions</a></li>  
			</ol>
		</div>
<div class="panel panel-default panel-default-list"
			st-table="displayedCollection1" st-safe-src="rowCollection1"> 
 			<div class="panel-body">
				<form class="form-horizontal" name="vesselPerfForm" novalidate
					method="POST">
					<div class="row">
						<div class="col-sm-12">
							<fieldset>

								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">From
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="bunkerfromDate">
												<input type="text" class="form-control input-sm"
													name="bunkerfromDate" placeholder="dd/mm/yyyy" id="bunkertxtfromDate"
													ng-model="vesselPerf.bunkerfromDate" friendly-name="From Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 

								</div>
								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">To
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="bunkertoDate">
												<input type="text" class="form-control input-sm"
													name="bunkertoDate" placeholder="dd/mm/yyyy" id="bunkertxttoDate"
													ng-model="vesselPerf.bunkertoDate" friendly-name="To Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 
								</div> 
								<div class="col-md-4">
								<div class="form-group">
										<label class="col-md-5 control-label"> Vessel </label>
										<div class="col-md-6">
											<selectivity list="vesselList"
												property="vesselPerf.bunkerVessel" id="bunkerVessel"
												name="bunkerVessel" ng-model="vesselPerf.bunkerVessel"
												friendly-name="bunkerVessel" form-name="vesselPerfForm"></selectivity>
										</div>
									</div>
								</div>
								
								<div class="col-md-4">
								<div class="form-group">
										<label class="col-md-5 control-label"> Voyage </label>
										<div class="col-md-6">
											<selectivity list="voaygeList"
												property="vesselPerf.bunkerVoyage" id="bunkerVoyage"
												name="bunkerVoyage" ng-model="vesselPerf.bunkerVoyage"
												friendly-name="bunkerVoyage" form-name="vesselPerfForm"></selectivity>
										</div>
									</div>
								</div>
								
								 <div class="col-md-4"> 
									<div class="form-group">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-6">
										<select id="txtGroupCodebunker" multiple="multiple" name="multiselect[]" ng-model="vesselPerf.bunkerobjSectorCodes"
						    					 ng-options="option.text for option in serviceList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select> 
										</div>
									</div>
									 
								</div>
								<div class="col-md-4">
									<div class="form-group">
										<label class="col-md-5 control-label"> Type </label>
										<div class="col-md-6">
											<selectivity list="bunkerTypeList"
												property="bunkerType" id="bunkerType"
												name="bunkerType" ng-model="bunkerType"
												friendly-name="bunkerType" form-name="bunkerType"></selectivity>
										</div>
									</div>
								</div>

								<br>
								 <br>
					    <br><br>
					    
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div id="bunkerConsumptionChart"> 
								<figure class="highcharts-figure">
								   <div  id="bunkerBack" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button 
								style="background: #ff4343; border: 2px solid #b05b5b; border-radius: 8px;color: white;"
								 ng-click="bunkerChartfun('BUNKER_CONSUMPTION')">Back</button></div>    
	 		   						<div id="bunker" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					 
  							</div>
							
							<!-- Added Bunker Cost Type Chart -->
							<div id="bunkerCostChart"> 
								<figure class="highcharts-figure">
								   <div  id="bunkerCostBack" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button 
										style="background: #ff4343; border: 2px solid #b05b5b; border-radius: 8px;color: white;"
								 		ng-click="bunkerChartfun('BUNKER_COST')">Back</button></div>    
									<div id="bunkerCost" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
										border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
								</figure> 
							</div>  
							<!-- ----------------------------- -->
						 <!--<div class="col-md-6"> 
								<figure class="highcharts-figure">
								   <div  id="bunkerBack" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button 
								style="background: #ff4343; border: 2px solid #b05b5b; border-radius: 8px;color: white;"
								 ng-click="bunkerChartfun()">Back</button></div>    
	 		   						<div id="bunker" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					 
  							</div>
							
							 Added Bunker Cost Type Chart 
							<div class="col-md-6"> 
								<figure class="highcharts-figure">
								   <div  id="bunkerCostBack" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button 
										style="background: #ff4343; border: 2px solid #b05b5b; border-radius: 8px;color: white;"
								 		ng-click="bunkerChartfun()">Back</button></div>    
									<div id="bunkerCost" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
										border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
								</figure> 
							</div>  -->
							<!-- ----------------------------- -->
					    </div> 
							</fieldset>
						</div>
					</div>
					<br>
					<div class="form-actions">
						<div class="row"> 
							<div class="col-md-12"> 
								<div class="btn btn-success" style="background: #29884f; border-color: #29884f;" data-ng-click="bunkerChartfun('')">
									<i class="fa fa-bar-chart"></i> Bunker Chart
								</div> 
								<button id="exportXl" class="btn btn-primary"
										data-ng-click="bunkerExcel()" type="button">
										<i class="fa fa-print"></i> Export
									</button>
									<a id="bunkerExport"
										href="filePath/KpiDashboardBunker.xls"
										download="KpiDashboardBunker.xls"></a>
								<button   class="btn btn-primary" style="background: #243462;"
										data-ng-click="rateDialog('ratelineChart')" type="button">
										<i class="fa fa-line-chart"></i> Rate Chart
									</button>
								<!-- <div class="btn btn-success" data-ng-click="reset()"
									type="button">
									<i class="fa fa-refresh"></i> Reset
								</div> --> 
							 </div>  
						</div>
					</div>
					  

				</form>
			</div>
		</div>
</div>
</div>
 
 
 <!-- **************************************************  Charter Chart ************************************************************** -->
 
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold" style="text-align: center;
		background-color:   !important;color: white;">
			<ol class="breadcrumb inline-block padding-left-10">
				<li style="font-size: 20px;"><a>Charter Hire Cost </a></li> 

			</ol>
		</div>
		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection" st-safe-src="rowCollection"> 
 			<div class="panel-body">
				<form class="form-horizontal" name="vesselPerfForm" novalidate
					method="POST">
					<div class="row">
						<div class="col-sm-12">
							<fieldset>

								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">From
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="charterfromDate">
												<input type="text" class="form-control input-sm"
													name="charterfromDate" placeholder="dd/mm/yyyy" id="chartertxtfromDate"
													ng-model="vesselPerf.charterfromDate" friendly-name="From Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 

								</div>
								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">To
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="chartertoDate">
												<input type="text" class="form-control input-sm"
													name="chartertoDate" placeholder="dd/mm/yyyy" id="chartertxttoDate"
													ng-model="vesselPerf.chartertoDate" friendly-name="To Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 
								</div>
								  <div class="col-md-4">
								<div class="form-group">
										<label class="col-md-5 control-label"> Vessel </label>
										<div class="col-md-6">
											<selectivity list="vesselList"
												property="vesselPerf.charterVessel" id="charterVessel"
												name="charterVessel" ng-model="vesselPerf.charterVessel"
												friendly-name="charterVessel" form-name="vesselPerfForm"></selectivity>
										</div>
									</div>
								</div>
								
								<div class="col-md-4">
								<div class="form-group">
										<label class="col-md-5 control-label"> Voyage </label>
										<div class="col-md-6">
											<selectivity list="voaygeList"
												property="vesselPerf.charterVoyage" id="charterVoyage"
												name="charterVoyage" ng-model="vesselPerf.charterVoyage"
												friendly-name="bunkerVoyage" form-name="vesselPerfForm"></selectivity>
										</div>
									</div>
								</div>  
								
								  <div class="col-md-4"> 
									<div class="form-group">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-6">
										<select id="txtGroupCodecharter" multiple="multiple" name="multiselect[]" ng-model="vesselPerf.charterobjSectorCodes"
						    					 ng-options="option.text for option in serviceList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select> 
										</div>
									</div>
									 
								</div>  
								<br>
								 <br>
					    <br><br>
					    
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-8"> 
								<figure class="highcharts-figure">
								<div  id="charterBack" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button 
								style="background: #ff4343; border: 2px solid #b05b5b; border-radius: 8px;color: white;"
								 ng-click="charterfunction()">Back</button></div>    
								  <div  id="toggle4" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button 
								style="background: #a7a7a7; border: 2px solid lightgray; border-radius: 8px;" ng-click="toggleOrder4()">Order</button></div>  
	 		   						<div id="charter" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					 
  							</div>  
					    </div>
					         
							</fieldset>
						</div>
					</div>
					<br>
					<div class="form-actions">
						<div class="row"> 
							<div class="col-md-12"> 
								<div class="btn btn-success" style="background: #166680; border-color: #2386d6;" data-ng-click="charterfunction()">
									<i class="fa fa-bar-chart"></i>Charter Chart
								</div> 
								<button id="exportXl" class="btn btn-primary"
										data-ng-click="charterExcel()" type="button">
										<i class="fa fa-print"></i> Export
									</button>
									<a id="charterExport"
										href="filePath/KpiDashboardCharter.xls"
										download="KpiDashboardCharter.xls"></a>
								<!-- <div class="btn btn-success" data-ng-click="reset()"
									type="button">
									<i class="fa fa-refresh"></i> Reset
								</div>  -->
							 </div>  
						</div>
					</div>
					  

				</form>
			</div>
		</div>
	</div>
</div> 
 
 
 
  <!-- **************************************************  Port cost Chart ************************************************************** -->
 
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold" style="text-align: center;
		background-color:   !important;color: white;">
			<ol class="breadcrumb inline-block padding-left-10">
				<li style="font-size: 20px;"><a>Port Cost </a></li> 

			</ol>
		</div>
		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection" st-safe-src="rowCollection"> 
 			<div class="panel-body">
				<form class="form-horizontal" name="vesselPerfForm" novalidate
					method="POST">
					<div class="row">
						<div class="col-sm-12">
							<fieldset>

								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">From
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="portfromDate">
												<input type="text" class="form-control input-sm"
													name="portfromDate" placeholder="dd/mm/yyyy" id="porttxtfromDate"
													ng-model="vesselPerf.portfromDate" friendly-name="From Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 

								</div>
								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">To
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="porttoDate">
												<input type="text" class="form-control input-sm"
													name="porttoDate" placeholder="dd/mm/yyyy" id="porttxttoDate"
													ng-model="vesselPerf.porttoDate" friendly-name="To Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 
								</div>
								 <div class="col-md-4">
								<div class="form-group">
										<label class="col-md-5 control-label"> Vessel </label>
										<div class="col-md-6">
											<selectivity list="vesselList"
												property="vesselPerf.portVessel" id="portVessel"
												name="portVessel" ng-model="vesselPerf.portVessel"
												friendly-name="charterVessel" form-name="vesselPerfForm"></selectivity>
										</div>
									</div>
								</div>
								
								<div class="col-md-4">
								<div class="form-group">
										<label class="col-md-5 control-label"> Voyage </label>
										<div class="col-md-6">
											<selectivity list="voaygeList"
												property="vesselPerf.portVoyage" id="portVoyage"
												name="portVoyage" ng-model="vesselPerf.portVoyage"
												friendly-name="bunkerVoyage" form-name="vesselPerfForm"></selectivity>
										</div>
									</div>
								</div>   
								
								  <div class="col-md-4"> 
									<div class="form-group">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-6">
										<select id="txtGroupCodeport" multiple="multiple" name="multiselect[]" ng-model="vesselPerf.portobjSectorCodes"
						    					 ng-options="option.text for option in serviceList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select> 
										</div>
									</div>
									 
								</div>  

								<br>
								 <br>
					    <br><br>
					    
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-8"> 
								<figure class="highcharts-figure">
								<div  id="portCostBack" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button 
								style="background: #ff4343; border: 2px solid #b05b5b; border-radius: 8px;color: white;"
								 ng-click="portCostfunction()">Back</button></div>  
								  <div  id="toggle5" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button 
								style="background: #a7a7a7; border: 2px solid lightgray; border-radius: 8px;" ng-click="toggleOrder5()">Order</button></div>  
	 		   						<div id="portCost" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					 
  							</div>  
					    </div>
					         
							</fieldset>
						</div>
					</div>
					<br>
					<div class="form-actions">
						<div class="row"> 
							<div class="col-md-12"> 
								<div class="btn btn-success" style="background: #4138c5; border-color: #4138c5;" data-ng-click="portCostfunction()">
									<i class="fa fa-bar-chart"></i>Port cost Chart
								</div> 
								<button id="exportXl" class="btn btn-primary"
										data-ng-click="portExcel()" type="button">
										<i class="fa fa-print"></i> Export
									</button>
									<a id="portExport"
										href="filePath/KpiDashboardPortCost.xls"
										download="KpiDashboardPortCost.xls"></a>
								<!-- <div class="btn btn-success" data-ng-click="reset()"
									type="button">
									<i class="fa fa-refresh"></i> Reset
								</div>  -->
							 </div>  
						</div>
					</div>
					  

				</form>
			</div>
		</div>
	</div>
</div> 




 
  <!-- **************************************************  Misc cost Chart ************************************************************** -->
 
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold" style="text-align: center;
		background-color:    !important;color: white;">
			<ol class="breadcrumb inline-block padding-left-10">
				<li style="font-size: 20px;"><a>Miscellaneous Cost</a></li> 

			</ol>
		</div>
		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection" st-safe-src="rowCollection"> 
 			<div class="panel-body">
				<form class="form-horizontal" name="vesselPerfForm" novalidate
					method="POST">
					<div class="row">
						<div class="col-sm-12">
							<fieldset>

								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">From
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="miscfromDate">
												<input type="text" class="form-control input-sm"
													name="miscfromDate" placeholder="dd/mm/yyyy" id="misctxtfromDate"
													ng-model="vesselPerf.miscfromDate" friendly-name="From Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 

								</div>
								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">To
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="misctoDate">
												<input type="text" class="form-control input-sm"
													name="misctoDate" placeholder="dd/mm/yyyy" id="misctxttoDate"
													ng-model="vesselPerf.misctoDate" friendly-name="To Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 
								</div>
								  <div class="col-md-4">
								<div class="form-group">
										<label class="col-md-5 control-label"> Vessel </label>
										<div class="col-md-6">
											<selectivity list="vesselList"
												property="vesselPerf.miscVessel" id="miscVessel"
												name="miscVessel" ng-model="vesselPerf.miscVessel"
												friendly-name="miscVessel" form-name="vesselPerfForm"></selectivity>
										</div>
									</div>
								</div>
								
								<div class="col-md-4">
								<div class="form-group">
										<label class="col-md-5 control-label"> Voyage </label>
										<div class="col-md-6">
											<selectivity list="voaygeList"
												property="vesselPerf.miscVoyage" id="miscVoyage"
												name="miscVoyage" ng-model="vesselPerf.miscVoyage"
												friendly-name="miscVoyage" form-name="vesselPerfForm"></selectivity>
										</div>
									</div>
								</div>   
								
								  <div class="col-md-4"> 
									<div class="form-group">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-6">
										<select id="txtGroupCodemisc" multiple="multiple" name="multiselect[]" ng-model="vesselPerf.miscobjSectorCodes"
						    					 ng-options="option.text for option in serviceList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select> 
										</div>
									</div>
									 
								</div>  

								<br>
								 <br>
					    <br><br>
					    
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-8"> 
								<figure class="highcharts-figure">
								  <div  id="miscCostBack" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button 
								style="background: #ff4343; border: 2px solid #b05b5b; border-radius: 8px;color: white;"
								 ng-click="miscCostfunction()">Back</button></div>  
								 <div  id="toggle6" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button 
								style="background: #a7a7a7; border: 2px solid lightgray; border-radius: 8px;" ng-click="toggleOrder6()">Order</button></div>  
	 		   						<div id="miscCost" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					 
  							</div>  
					    </div>
					         
							</fieldset>
						</div>
					</div>
					<br>
					<div class="form-actions">
						<div class="row"> 
							<div class="col-md-12"> 
								<div class="btn btn-success" style="background: #b57c00; border-color: #b57c00;" data-ng-click="miscCostfunction()">
									<i class="fa fa-bar-chart"></i>Miscellaneous cost Chart
								</div> 
								<button class="btn btn-primary"
										data-ng-click="miscExcel()" type="button">
										<i class="fa fa-print"></i> Export
									</button>
									<a id="miscExport"
										href="filePath/KpiDashboardMisc.xls"
										download="KpiDashboardMisc.xls"></a>
								<!-- <div class="btn btn-success" data-ng-click="reset()"
									type="button">
									<i class="fa fa-refresh"></i> Reset
								</div> --> 
							 </div>  
						</div>
					</div>
					  

				</form>
			</div>
		</div>
	</div>
</div> 
 
 
 <!-- **************************************************  berthing Delay ************************************************************** -->
 
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold" style="text-align: center;
		background-color:   !important;color: white;">
			<ol class="breadcrumb inline-block padding-left-10">
				<li style="font-size: 20px;"><a>Berthing Delay</a></li> 

			</ol>
		</div>
		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection" st-safe-src="rowCollection"> 
 			<div class="panel-body">
				<form class="form-horizontal" name="vesselPerfForm" novalidate
					method="POST">
					<div class="row">
						<div class="col-sm-12">
							<fieldset>

								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">From
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="fromDate">
												<input type="text" class="form-control input-sm"
													name="fromDate" placeholder="dd/mm/yyyy" id="txtfromDate"
													ng-model="vesselPerf.fromDate" friendly-name="From Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 

								</div>
								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">To
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="toDate">
												<input type="text" class="form-control input-sm"
													name="toDate" placeholder="dd/mm/yyyy" id="txttoDate"
													ng-model="vesselPerf.toDate" friendly-name="To Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 
								</div>
								
								 <div class="col-md-4"> 
									<div class="form-group">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-6">
										<select id="txtGroupCode" multiple="multiple" name="multiselect[]" ng-model="vesselPerf.objSectorCodes"
						    					 ng-options="option.text for option in serviceList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select> 
										</div>
									</div>
									 
								</div> 

								<br>
								 <br>
					    <br><br>
					    
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-8"> 
								<figure class="highcharts-figure">
								  <div  id="toggle1" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button 
								style="background: #a7a7a7; border: 2px solid lightgray; border-radius: 8px;" ng-click="toggleOrder1()">Order</button></div>  
	 		   						<div id="container1" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					 
  							</div>  
					    </div>
					         
							</fieldset>
						</div>
					</div>
					<br>
					<div class="form-actions">
						<div class="row"> 
							<div class="col-md-12"> 
								<div class="btn btn-success" style="background: #1fbaec; border-color: #1fbaec;" data-ng-click="chartfunction1()">
									<i class="fa fa-bar-chart"></i> Berthing Delay Chart
								</div> 
								<!-- <div class="btn btn-success" data-ng-click="reset()"
									type="button">
									<i class="fa fa-refresh"></i> Reset
								</div> --> 
							 </div>  
						</div>
					</div>
					  

				</form>
			</div>
		</div>
	</div>
</div> 


<!-- ************************************************ Waiting Time ************************************************************** -->


<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold" style="text-align: center;
		background-color:   !important;color: white;">
			<ol class="breadcrumb inline-block padding-left-10">
				<li style="font-size: 20px;"><a>Waiting Time</a></li> 

			</ol>
		</div>
<div class="panel panel-default panel-default-list"
			st-table="displayedCollection1" st-safe-src="rowCollection1"> 
 			<div class="panel-body">
				<form class="form-horizontal" name="vesselPerfForm" novalidate
					method="POST">
					<div class="row">
						<div class="col-sm-12">
							<fieldset>

								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">From
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="waitingfromDate">
												<input type="text" class="form-control input-sm"
													name="waitingfromDate" placeholder="dd/mm/yyyy" id="waitingtxtfromDate"
													ng-model="vesselPerf.waitingfromDate" friendly-name="From Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 

								</div>
								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">To
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="waitingtoDate">
												<input type="text" class="form-control input-sm"
													name="waitingtoDate" placeholder="dd/mm/yyyy" id="waitingtxttoDate"
													ng-model="vesselPerf.waitingtoDate" friendly-name="To Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 
								</div>
								
								 <div class="col-md-4"> 
									<div class="form-group">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-6">
										<select id="txtGroupCodeNew" multiple="multiple" name="multiselect[]" ng-model="vesselPerf.waitingobjSectorCodes"
						    					 ng-options="option.text for option in serviceList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select> 
										</div>
									</div>
									 
								</div> 

								<br>
								 <br>
					    <br><br>
					    
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-8"> 
								<figure class="highcharts-figure">
								  <div  id="toggle2" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button 
								style="background: #a7a7a7; border: 2px solid lightgray; border-radius: 8px;" ng-click="toggleOrder2()">Order</button></div>  
	 		   						<div id="waitingTime" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					 
  							</div>  
					    </div> 
							</fieldset>
						</div>
					</div>
					<br>
					<div class="form-actions">
						<div class="row"> 
							<div class="col-md-12"> 
								<div class="btn btn-success" style="background: #c24a9c; border-color: #c24a9c;" data-ng-click="waitingChart()">
									<i class="fa fa-bar-chart"></i> Waiting Time Chart
								</div> 
								<!-- <div class="btn btn-success" data-ng-click="reset()"
									type="button">
									<i class="fa fa-refresh"></i> Reset
								</div> --> 
							 </div>  
						</div>
					</div>
					  

				</form>
			</div>
		</div>
</div>
</div>


<!-- ************************************************ Productivity   ************************************************************** -->


<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold" style="text-align: center;
		background-color:   !important;color: white;">
			<ol class="breadcrumb inline-block padding-left-10">
				<li style="font-size: 20px;"><a>Productivity</a></li>  
			</ol>
		</div>
<div class="panel panel-default panel-default-list"
			st-table="displayedCollection1" st-safe-src="rowCollection1"> 
 			<div class="panel-body">
				<form class="form-horizontal" name="vesselPerfForm" novalidate
					method="POST">
					<div class="row">
						<div class="col-sm-12">
							<fieldset>

								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">From
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="prodfromDate">
												<input type="text" class="form-control input-sm"
													name="prodfromDate" placeholder="dd/mm/yyyy" id="prodtxtfromDate"
													ng-model="vesselPerf.prodfromDate" friendly-name="From Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 

								</div>
								<div class="col-md-4">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">To
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="prodtoDate">
												<input type="text" class="form-control input-sm"
													name="prodtoDate" placeholder="dd/mm/yyyy" id="prodtxttoDate"
													ng-model="vesselPerf.prodtoDate" friendly-name="To Date"
													form-name="vesselPerfForm" /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>

										</div>
									</div> 
								</div>
								
								<div class="col-md-4"> 
									<div class="form-group">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-6">
										<select id="txtGroupCodeprod" multiple="multiple" name="multiselect[]" ng-model="vesselPerf.prodobjSectorCodes"
						    					 ng-options="option.text for option in serviceList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select> 
										</div>
									</div>
									 
								</div>

								<br>
								 <br>
					    <br><br>
					    
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-8"> 
								<figure class="highcharts-figure">
								  <div  id="toggle3" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button 
								style="background: #a7a7a7; border: 2px solid lightgray; border-radius: 8px;" ng-click="toggleOrder3()">Order</button></div>  
	 		   						<div id="productivty" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					 
  							</div>  
					    </div> 
							</fieldset>
						</div>
					</div>
					<br>
					<div class="form-actions">
						<div class="row"> 
							<div class="col-md-12"> 
								<div class="btn btn-success" style="background: #873cdd; border-color: #873cdd;" data-ng-click="ProductivityChart()">
									<i class="fa fa-bar-chart"></i> Productivity Chart
								</div> 
								<!-- <div class="btn btn-success" data-ng-click="reset()"
									type="button">
									<i class="fa fa-refresh"></i> Reset
								</div>  -->
							 </div>  
						</div>
					</div>
					  

				</form>
			</div>
		</div>
</div>
</div>

<script type="text/ng-template" id="fileModal">
 <div class="modal-header"><b>Rate Chart</b></div>
  <div class="row">
				 <div class="col-sm-12">
							<fieldset> 
								 <div class="col-md-12" style="padding-top: 10px;">
								<div class="form-group">
										<label class="col-md-5 control-label" style="text-align:right;"> Port </label>
										<div class="col-md-3">
											<selectivity list="polList"
												property="vesselPerf.bunkerPort" id="bunkerPort"
												name="port" ng-model="vesselPerf.bunkerPort"
												friendly-name="port" form-name="vesselPerfForm"></selectivity>
										</div>
									</div>
								</div> 
								<br>
								 <br>
					    <br><br>
					    
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-12"> 
								<figure class="highcharts-figure"> 
	 		   						<div id="ratelineChart" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					 
  							</div>  
					    </div> 
							</fieldset>
						</div>
					</div>
  <div class="modal-footer"> 
  <!-- <a href="assets/docs/Port_memo_sample.xlsx" class="control-label">Download sample excel file</a> -->
   <button class="btn btn-info" type="button" ng-click="uploadVesselCharter('ratelineChart')"><i class="fa fa-bar-chart"></i>Rate Chart</button>
   <button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
  </div>
 </script>

