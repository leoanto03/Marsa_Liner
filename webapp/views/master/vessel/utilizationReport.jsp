<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
 <style>
 #loadButton {
           /*  position: absolute;
		    bottom: 13px;
		    left: 472px; */
		    box-shadow: 0px 2px 3px #000000b8;
		    font-weight: 600;
		    /* font-size: 14px; */
		    padding: 3px;
		    background-color: #fbbc05;
		    border: 1px solid #fbbc05;
		    border-radius: 4px;
		    cursor: pointer;
        } 
        
   #dischargeButton {
            /* position: absolute;
		    bottom: 13px;
		    left: 307px; */
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #34A853;
		    border: 1px solid #34A853;
		    border-radius: 4px;
		    cursor: pointer;
        } 
        
  #prodButton {
            /* position: absolute;
		    bottom: 13px;
		    left: 100px; */
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #4285F4;
		    border: 1px solid #4285F4;
		    border-radius: 4px;
		    cursor: pointer;
        }
        
  #mphButton {
           /*  position: absolute;
		    bottom: 13px;
		    left: 605px; */
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #c64bf1;
		    border: 1px solid #c64bf1;
		    border-radius: 4px;
		    cursor: pointer;
        } 
        
  #backButton {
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
        
   #mphbackButton {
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
        
 #dischargebackButton {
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
        
    /* Consolidate */
    
    #ConsolidateloadButton { 
		    box-shadow: 0px 2px 3px #000000b8;
		    font-weight: 600;
 		    padding: 3px;
		    background-color: #fbbc05;
		    border: 1px solid #fbbc05;
		    border-radius: 4px;
		    cursor: pointer;
        } 
        
   #ConsolidatedischargeButton { 
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #34A853;
		    border: 1px solid #34A853;
		    border-radius: 4px;
		    cursor: pointer;
        } 
        
  #ConsolidateprodButton { 
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #4285F4;
		    border: 1px solid #4285F4;
		    border-radius: 4px;
		    cursor: pointer;
        }
        
  #ConsolidatemphButton { 
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #c64bf1;
		    border: 1px solid #c64bf1;
		    border-radius: 4px;
		    cursor: pointer;
        } 
        
    #ConsolidateTeusButton { 
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #4bf1e2;
		    border: 1px solid #4bf1e2;
		    border-radius: 4px;
		    cursor: pointer;
        } 
        
  #tuesButton { 
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #4bf1e2;
		    border: 1px solid #4bf1e2;
		    border-radius: 4px;
		    cursor: pointer;
        } 
        
    #tonnageButton { 
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #777;
		    border: 1px solid #777;
		    border-radius: 4px;
		    cursor: pointer;
        }
        
   #tonButton { 
		    font-weight: 600;
		    box-shadow: 0px 2px 3px #000000b8;
		    padding: 3px;
		    background-color: #777;
		    border: 1px solid #777;
		    border-radius: 4px;
		    cursor: pointer;
        }
        
  #ConsolidatebackButton {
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
        
   #ConsolidatemphbackButton {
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
        
 #ConsolidatedischargebackButton {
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
        
  #ConsolidateprodbackButton {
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
        
   #ConsolidateTeusbackButton {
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
   
  #tuesBackButton {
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
        
           
   #tonnageBackButton {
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
 #tonBackButton {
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
 </style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a> MIS </a></li>
				<li><a>Utilization</a></li>
				<li><a>Bound Wise Utilization</a></li>

			</ol>
		</div>
		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection" st-safe-src="rowCollection">

			<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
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
									<!-- <div class="form-group">
										<label class="col-md-5 control-label"> Port </label>
										<div class="col-md-6">
											<selectivity list="polList" property="vesselPerf.portCode"
												id="portCode" name="portCode" ng-model="vesselPerf.portCode"></selectivity>
										</div>
									</div> 
									<div class="form-group">
										<label class="col-md-5 control-label"> Vessel </label>
										<div class="col-md-6">
											<selectivity list="vesselList"
												property="vesselPerf.vesselCode" id="vesselCode"
												name="vesselCode" ng-model="vesselPerf.vesselCode"
												friendly-name="Vessel" form-name="vesselPerfForm"></selectivity>
										</div>
									</div>
 
 									<div class="form-group">
										<label class="col-md-5 control-label"> Port ISO </label>
										<div class="col-md-6">
											<selectivity list="portISOList" property="vesselPerf.portISO"
												id="portISO" name="portISO" ng-model="vesselPerf.portISO"
												friendly-name="Vessel" form-name="vesselPerfForm"></selectivity>
										</div>
									</div> -->
									
									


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
									
									<!-- <div class="form-group">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-6">
										<select id="txtGroupCode" multiple="multiple" name="multiselect[]" ng-model="vesselPerf.objSectorCodes"
						    					 ng-options="option.text for option in serviceList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
											<selectivity list="serviceList" property="vesselPerf.service"
												id="service" name="service" ng-model="vesselPerf.service"></selectivity>
										</div>
									</div>
									 -->
									
								<!-- 	<div class="form-group">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-6">
											<selectivity list="serviceList"
												property="vesselPerf.service" id="service"
												name="service" ng-model="vesselPerf.service"
												friendly-name="service" form-name="vesselPerfForm"></selectivity>
										</div>
									</div> -->
									<!-- <div class="form-group">
										<label class="col-md-5 control-label"> Vessel Optr </label>
										<div class="col-md-6">
											<selectivity list="optrList" property="vesselPerf.vesselOptr"
												id="vesselOptr" name="vesselOptr" ng-model="vesselPerf.vesselOptr"
												friendly-name="vesselOptr" form-name="vesselPerfForm"></selectivity>
										</div>
									</div> -->

								</div>
								<div class="col-md-4">
									  
									<div class="form-group">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-6">
											<selectivity list="serviceList"
												property="vesselPerf.service" id="service"
												name="service" ng-model="vesselPerf.service"
												friendly-name="service" form-name="vesselPerfForm"></selectivity>
										</div>
									</div>
								 

								</div>

								<br><br><br>
								
					  
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-6">
								<figure class="highcharts-figure">
	 		   						<div id="container1" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 0px 0px;"></div> 
	 		   						<div id="container3" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 0px 0px;"></div> 
	 		   					</figure> 
  							</div> 
  							<div class="col-md-6">
								<figure class="highcharts-figure">
	 		   						<div id="container2" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 0px 0px;"></div> 
	 		   						<div id="container4" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 0px 0px;"></div> 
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
								 <div class="btn btn-success" style="background: #2386d6; border-color: #2386d6;" data-ng-click="chartfunction()">
									<i class="fa fa-line-chart"></i> Line Chart
								</div>
								  <a id="excelForRef" stype="display:none"
									href="filePath/UTILIZATION_REPORT.xls"
									download="UTILIZATION_REPORT.xls"></a>
									<a id="excelForRefIMS" stype="display:none"
									href="filePath/UTILIZATION_REPORT_IMS.xlsx"
									download="UTILIZATION_REPORT_IMS.xlsx"></a>
									<a id="excelForRefJJS" stype="display:none"
									href="filePath/UTILIZATION_REPORT_JJS.xlsx"
									download="UTILIZATION_REPORT_JJS.xlsx"></a>
								<div class="btn btn-primary" ng-click="exportExcelForRef()">
									<i class="fa fa-search"></i>Export Excel
								</div>  
								<div class="btn btn-success" data-ng-click="reset()"
									type="button">
									<i class="fa fa-refresh"></i> Refresh
								</div>
								<!-- <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button> -->
							</div>



						</div>
					</div>
					<%-- <div class="table-responsive ">
						<table class="table table-striped table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
							<thead>
								<tr>
									<!-- <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th> -->

									<th class="sorting width_10" st-sort="paymentInformationNo">Vessel</th>
									<th class="sorting width_10" st-sort="paymentInformationDate">Voyage</th>
									<th class="sorting width_10" st-sort="companyName">Port</th>
									<th class="sorting width_10" st-sort="supplierName">Port
										Seq</th>
									<th class="sorting width_10" st-sort="status">Vessel Flag</th>
									<th class="sorting width_12" st-sort="status">Vessel
										Arrived Outer Harbour(EOSP) On</th>
									<th class="sorting width_12" st-sort="status">VesselArrived
										Pilot Station ON</th>
									<th class="sorting width_12" st-sort="status">AnchoredON</th>
									<th class="sorting width_12" st-sort="status">AnchorAway</th>
									<th class="sorting width_12" st-sort="status">Pilot On
										Board ON</th>
									<th class="sorting width_12" st-sort="status">PilotAway</th>
									<th class="sorting width_12" st-sort="status">BerthedON</th>
									<th class="sorting width_7" st-sort="status">Berth Number</th>
									<th class="sorting width_7" st-sort="status">No of Tugs</th>
									<th class="sorting width_10" st-sort="status">Arrival
										Draft FWD</th>
									<th class="sorting width_10" st-sort="status">Arrival
										Draft AFT</th>
									<th class="sorting width_12" st-sort="status">Expected
										Time of Departure</th>
									<th class="sorting width_10" st-sort="status">Berthing
										Delay</th>

									<th class="sorting width_12" st-sort="status">Departure
										Date</th>
									<th class="sorting width_10" st-sort="status">Commenced
										Loading</th>
									<th class="sorting width_10" st-sort="status">Completed
										Loading</th>
									<th class="sorting width_10" st-sort="status">Commenced
										Discharge</th>
									<th class="sorting width_12" st-sort="status">P.O.B
										forSailing</th>
									<th class="sorting width_10" st-sort="status">Vessel Ready
										ForSailing</th>
									<th class="sorting width_10" st-sort="status">Completed
										Discharge</th>
									<th class="sorting width_10" st-sort="status">Commencement
										of Sea Passage(COSP)</th>
									<th class="sorting width_10" st-sort="status">Vessel
										Unberthed</th>
									<th class="sorting width_10" st-sort="status">Next Port</th>
									<th class="sorting width_10" st-sort="status">Draft Aft</th>
									<th class="sorting width_10" st-sort="status">Draft Fwd</th>
									<th class="sorting width_12" st-sort="status">ETA Next
										Port</th>
									<th class="sorting width_10" st-sort="status">Speed</th>
									<th class="sorting width_10" st-sort="status">Miscellaneous
										Cost</th>
									<th class="sorting width_10" st-sort="status">No of
										Hatches</th>
									<th class="sorting width_10" st-sort="status">Total Hatch
										Cover Moves</th>
									<th class="sorting width_5" st-sort="status">Gearbox</th>
									<th class="sorting width_10" st-sort="status">Port Stay</th>
									<th class="sorting width_5" st-sort="status">No. Of
										Auxillaries</th>
									<!-- <th class="sorting width_10" st-sort="status">Slot Loss</th> -->
									<th class="sorting width_5" st-sort="status">Fo
										Consumption Qty</th>
									<th class="sorting width_5" st-sort="status">Go
										Consumption Qty</th>
									<th class="sorting width_5" st-sort="status">Fo Supplied
										Qty</th>
									<th class="sorting width_5" st-sort="status">Fo Supplied
										Rate</th>
									<th class="sorting width_5" st-sort="status">Go Supplied
										Qty</th>
									<th class="sorting width_5" st-sort="status">Go Supplied
										Rate</th>
									<th class="sorting width_5" st-sort="status">Week No</th>
									<th class="sorting width_5" st-sort="status">Idling Time-Post Berthing</th>
									<th class="sorting width_5" st-sort="status">Sailing Delay</th>
									<!-- <th class="sorting width_5" st-sort="status">Idle time at Unberth</th> -->
									<th class="sorting width_5" st-sort="status">Berth productivity</th>
									<!-- <th class="sorting width_5" st-sort="status">Terminal productivity</th> -->

									<!-- <th class="sorting width_5" >Actions</th> -->
								</tr>
								<!-- <tr>
      <th>
      </th>
      <th>
         <input st-search="paymentInformationNo" placeholder="Payment Order No" class="input-sm form-control" type="search" />
        </th>
         <th>
         <input st-search="paymentInformationDate" placeholder="Date" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="companyName" placeholder="Company" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="supplierName" placeholder="Supplier" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="statusName" placeholder="Status" class="input-sm form-control" type="search" />
        </th>
         
        <th></th>
      </tr> -->
							</thead>
							<tbody class="dataTables-Main-Body"
								ng-repeat="collection in displayedCollection">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
									<td>{{collection.vesselCode}}</td>
									<td>{{collection.voyageCode}}</td>
									<td>{{collection.port}}</td>
									<td>{{collection.portSeq}}</td>
									<td>{{collection.vesselFlag}}</td>
									<td class="sorting width_12">{{collection.eosp}}</td>
									<td>{{collection.pilotStation}}</td>
									<td>{{collection.anchored}}</td>
									<td>{{collection.anchoredAway}}</td>
									<td>{{collection.pilotOnBoard}}</td>
									<td>{{collection.pilotAway}}</td>
									<td>{{collection.berthed}}</td>
									<td>{{collection.berthNo}}</td>
									<td>{{collection.noOfTugs}}</td>
									<td>{{collection.draftFwd}}</td>
									<td>{{collection.draftAwt}}</td>
									<td>{{collection.etd}}</td>
									<td>{{collection.berthingDelay}}</td>
									<td>{{collection.departureDate}}</td>
									<td>{{collection.comLoading}}</td>
									<td>{{collection.compLoading}}</td>
									<td>{{collection.cmDischarged}}</td>
									<td>{{collection.pobForSail}}</td>
									<td>{{collection.vesselSail}}</td>
									<td>{{collection.compDischarge}}</td>
									<td>{{collection.cosp}}</td>
									<td>{{collection.vesselUnBerth}}</td>
									<td>{{collection.nxtPort}}</td>
									<td>{{collection.draftAf}}</td>
									<td>{{collection.draftFw}}</td>
									<td>{{collection.etaNxtPort}}</td>
									<td>{{collection.speed}}</td>
									<td>{{collection.miscCost}}</td>
									<td>{{collection.noOfHatches}}</td>
									<td>{{collection.totalHatches}}</td>
									<td>{{collection.gearBox}}</td>
									<td>{{collection.portStay}}</td>
									<td>{{collection.ancillaries}}</td>
									<!--  <td>{{collection.slotLoss}}</td> -->
									<td>{{collection.foConsumpionQty}}</td>
									<td>{{collection.goConsumptionQty}}</td>
									<!-- <td>{{collection.fuelSuppliedDate}}</td> -->
									<td>{{collection.foSuppliedQty}}</td>
									<td>{{collection.foSuppliedRate}}</td>
									<td>{{collection.goSuppliedQty}}</td>
									<td>{{collection.goSuppliedRate}}</td>
									<td>{{collection.weekNo}}</td>
									<td>{{collection.idlePostTime  | number:2}}</td>
									<td>{{collection.idleBerth  | number:2}}</td>
									<!-- <td>{{collection.idleUnBerth  | number:2}}</td> -->
									<td>{{collection.berthProd  | number:2}}</td>
									<!-- <td>{{collection.terminalProd  | number:2}}</td> -->


								</tr>
							</tbody>
						</table>
					</div>
					<footer class="panel-footer panel-footer-list">
						 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer> --%>

				</form>
			</div>
		</div>
	</div>
</div>
</div>
</div>



<%-- <div class="panel-body " st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="widget-body no-padding ">
				<div class="table-responsive ">
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
							<th class="width_12">Mail Date</th>
							<th class="width_15">Subject</th>
							<th class="width_15">Sender</th>
								<th class="width_8">Issue Type</th>
								<th class="width_8">Assigned To</th>
								<th class="width_8">Status</th>
								<th class="width_5">Action</th>
							</tr>
						</thead>
						<tbody data-ng-repeat="collection in displayedCollection ">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
							    <td data-ng-bind="collection.mailDate"></td> 	
							    <td data-ng-bind="collection.subject"></td>	
							    <td data-ng-bind="collection.sender"></td>						
							    <td data-ng-bind="collection.issueType"></td>
							    <td data-ng-bind="collection.assigendTo"></td>
								<td data-ng-bind="collection.status"></td>
							    
								<td class="td-actions text-center"><security:authorize
										access="hasRole('${form_code}_${modify}')">
										<span> <i class="fa  fa-pencil text-success text"
											data-ng-click="editRow(collection)"></i>
										</span>

							</tr>
						</tbody>
					</table>
				</div>
				<footer class="panel-footer">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div> --%>

