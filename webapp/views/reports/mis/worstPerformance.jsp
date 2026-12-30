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
  
 </style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a> Operations </a></li>
				<li><a>Reports</a></li>
				<li><a>Worst Performers</a></li>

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
	 		   					<div style="display: flex; justify-content: space-evenly;margin-top: -41px;">
	 		   					<div id="prodButton" ng-click="prodChartbtn()">
									Berth Productivity Chart
								</div>
 	 		   					<div id="sailButton" ng-click="sailingChartbtn()">
									Sailing Delay Chart
								</div>
								<div id="idlePostButton" ng-click="idlePostChartbtn()">
									Idle Time Post Berth Chart
								</div>
								<div id="portStayButton" ng-click="portStayChartbtn()">
									Port Stay Chart
								</div> 
								<div id="birthStayButton" ng-click="birthStayChartbtn()">
									Berth Stay Chart
								</div>  
								<div id="teusButton" ng-click="teusChartbtn()">
									Teus Chart
								</div>
								</div>
  							</div>  
					    </div>
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-8">
								<figure class="highcharts-figure">
   								  <div  id="toggle2" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button
   								style="background: #a7a7a7; border: 2px solid lightgray; border-radius: 8px;" ng-click="toggleOrder2()">Order</button></div> 
								
	 		   						<div id="container2" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					<div>
	 		   					<div id="prodbackButton" ng-click="backToLinechart()">
									<i class="fa fa-arrow-left"></i> Back
								</div>
								</div>
  							</div>  
					    </div>
					    
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-8">
								<figure class="highcharts-figure"> 
								  <div  id="toggle3" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button
								style="background: #a7a7a7; border: 2px solid lightgray; border-radius: 8px;" ng-click="toggleOrder3()">Order</button></div> 
								
	 		   						<div id="container3" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					<div>
	 		   					<div id="sailbackButton" ng-click="backToLinechart()">
									<i class="fa fa-arrow-left"></i> Back
								</div>
								</div>
  							</div>  
					    </div>
					    
					    
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-8">
								<figure class="highcharts-figure">

								 <div  id="toggle4" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button
								style="background: #a7a7a7; border: 2px solid lightgray; border-radius: 8px;" ng-click="toggleOrder4()">Order</button></div> 
								
	 		   						<div id="container4" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					<div>
	 		   					<div id="idlePostbackButton" ng-click="backToLinechart()">
									<i class="fa fa-arrow-left"></i> Back
								</div>
								</div>
  							</div>  
					    </div>
					    
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-8">
								<figure class="highcharts-figure">
									  <div  id="toggle5" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button
									style="background: #a7a7a7; border: 2px solid lightgray; border-radius: 8px;" ng-click="toggleOrder5()">Order</button></div>  
								
	 		   						<div id="container5" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					<div>
	 		   					<div id="portStaybackButton" ng-click="backToLinechart()">
									<i class="fa fa-arrow-left"></i> Back
								</div>
								</div>
  							</div>  
					    </div>
					    
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-8">
								<figure class="highcharts-figure">

								  <div  id="toggle6" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button
								 style="background: #a7a7a7; border: 2px solid lightgray; border-radius: 8px;" ng-click="toggleOrder6()">Order</button></div>  
								
	 		   						<div id="container6" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					<div>
	 		   					<div id="birthStayBackButton" ng-click="backToLinechart()">
									<i class="fa fa-arrow-left"></i> Back
								</div>
								</div>
  							</div>  
					    </div>  
					    <div class="col-md-12" style="display: flex;justify-content: center;"> 
						 <div class="col-md-8">
								<figure class="highcharts-figure">

								  <div  id="toggle7" style="bottom: -45px; position: relative; left: 26px; z-index: 10;"><button
								 style="background: #a7a7a7; border: 2px solid lightgray; border-radius: 8px;" ng-click="toggleOrder7()">Order</button></div>  
								
	 		   						<div id="container7" style="box-shadow:rgb(0 0 0 / 44%) 0px 0px 10px;
	 		   						border-radius: 15px;padding: 8px 0px 50px 0px;"></div> 
	 		   					</figure>
	 		   					<div>
	 		   					<div id="teusBackButton" ng-click="backToLinechart()">
									<i class="fa fa-arrow-left"></i> Back
								</div>
								</div>
  							</div>  
					    </div> 
					 
							</fieldset>
						</div>
					</div>
					<br>
					<div class="form-actions">
						<div class="row">


							<div class="col-md-12">
								<!-- <div class="btn btn-success" data-ng-click="search()" >
									<i class="fa fa-search"></i> Search
								</div>  -->
								<div class="btn btn-success" style="background: #2386d6; border-color: #2386d6;" data-ng-click="chartfunction1()">
									<i class="fa fa-bar-chart"></i> Worst Performer Chart
								</div> 
								<div class="btn btn-success" data-ng-click="reset()"
									type="button">
									<i class="fa fa-refresh"></i> Reset
								</div>
								<!-- <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button> -->
							</div>



						</div>
					</div>
					  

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

