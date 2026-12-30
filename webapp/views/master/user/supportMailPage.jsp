<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<div class="panel-body">
					<form class="form-horizontal" name="supportMailForm" novalidate
						method="post">
						<div class="row">
							<div class="col-sm-12">
								<fieldset>

									<div class="col-md-5">
										<div class="form-group">
											<label for="inputPassword" class="control-label col-md-5">Issue
												Date </label>
											<div class="col-md-6">
												<div class="input-group input-append date" id="issueDate">
													<input type="text" class="form-control input-sm"
														name="issueDate" placeholder="dd/mm/yyyy"
														id="txtIssueDate" ng-model="supportMail.issueDate" />
													<span class="input-group-addon add-on"> <span
														class="glyphicon glyphicon-calendar"></span>
													</span>
												</div>
												
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-5 control-label"> Status </label>
											<div class="col-md-6">
												<selectivity list="statusList" property="supportMail.status"
													id="stauts" name="status" ng-model="supportMail.status"
													friendly-name="Status" form-name="supportMailForm"></selectivity>
											</div>
										</div>




									</div>
									<div class="col-md-5">
										<div class="form-group">
											<label class="col-md-5 control-label"> Assigned To </label>
											<div class="col-md-6">
												<selectivity list="assignedToList"
													property="supportMail.assignedTo" id="assignedTo"
													name="assignedTo" ng-model="supportMail.assignedTo"
													friendly-name="Assigned To" form-name="supportMailForm"></selectivity>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-5 control-label"> Sender </label>
											<div class="col-md-6">
												<input type="text" class="form-control input-sm"
													ng-model="supportMail.sender" name="sender" id="sender">

											</div>
										</div>
									</div>

									<br>


								</fieldset>
							</fieldset>
						</div>   					
				</div>
			  <div class="row">
					<div class="col-sm-12">
					<div class="col-md-4">
							
							<button  class="btn btn-success col-md-8" data-ng-click="pushToDB()"
           type="button">
           Push To DB
           </button>
								
							</div>
						</div>
					
						<br>
						<div class="form-actions">
							<div class="row">


								<div class="col-md-12">
									<button id="exportXl" class="btn btn-success"
										data-ng-click="list()" type="button">
										<i class="fa fa-print"></i> Submit
									</button>
									<button id="exportXl" class="btn btn-success"
										data-ng-click="submit(supportMailForm)" type="button">
										<i class="fa fa-print"></i> Excel Export
									</button>
									<button class="btn btn-danger" type="reset"
										class="btn btn-success" ng-click="cancel()">
										<i class="fa fa-close"></i> Cancel
									</button>
								</div>


					</div>
					</div>  
				<br>   
				<div class="form-actions">
					<div class="row">
						

							</div>
						</div>

						<div class="panel panel-default panel-default-list"
							st-table="displayedCollection" st-safe-src="rowCollection">

							<!-- <div class="col-md-4  p-l-0 p-r-0 pull-right">
										<input type="text" st-search=""
											class="form-control input-sm p-tb-14 bg-white rounded padder"
											placeholder="Search">
									</div> -->
							<div class="panel-body float-left padding-0" style="width: 100%;">
								<div class="table-responsive ">
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="sorting width_10" st-sort="mailDate1">Mail
													Date</th>
												<th class="width_5">Sender</th>
												<th class="width_25">Subject</th>

												<th class="width_15">Issue Type</th>
												<th class="width_15">Assigned To</th>
												<th class="width_15">Status</th>
												<th class="width_7">Resolution/Remarks</th>
												<th class="width_5">Action</th>
											</tr>
											<!-- <tr>
					      
					      <th>
					         <input st-search="mailDate1" placeholder="Mail Date" class="input-sm form-control" type="search" />
					        </th>
					        <th>
					         <input st-search="sender" placeholder="Sender" class="input-sm form-control" type="search" />
					        </th>
					        </tr> -->
										</thead>
										<tbody data-ng-repeat="collection in displayedCollection ">
											<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
												<td>{{collection.mailDate1}}</td>
												<td data-ng-bind="collection.sender"></td>
												<td data-ng-bind="collection.subject"></td>
												
<!-- 												<td>{{collection.issueType}}</td> -->
<!-- 												<td >{{collection.popAssignedTo}}</td> -->
												
<!-- 												<td>{{collection.popStatus}}</td> -->
<!-- 		
										<td >{{collection.resolution}}</td> -->
										
										 <td><span> 
                                    <selectivity list="issueTypeList"  ng-show= collection.edit 
										property="collection.issueType" id="issueType"
										name="issueType" ng-model="collection.issueType"
										
										></selectivity>	

       <span ng-if= "!collection.edit" > {{collection.issueType}}</span>
        </span>
</td>
										 <td><span> 
                                    <selectivity list="assignedToList"  ng-show= collection.edit 
										property="collection.popAssignedTo" id="popAssignedTo"
										name="popAssignedTo" ng-model="collection.popAssignedTo"
										
										></selectivity>	

       <span ng-if= "!collection.edit" > {{collection.popAssignedTo}}</span>
        </span>
</td>

 <td><span> 
                                    <selectivity list="statusList"  ng-show= collection.edit 
										property="collection.popStatus" id="popStatus"
										name="popStatus" ng-model="collection.popStatus"
										
										></selectivity>	

       <span ng-if= "!collection.edit" > {{collection.popStatus}}</span>
        </span>
</td>

  <td><span> <textarea rows="1" cols="25"  ng-show= collection.edit name="resolution" id="resolution" ng-model=collection.resolution class="ng-pristine ng-valid ng-touched" style="">	</textarea>
<!--   <input ng-show= collection.edit type="text" ng-model=collection.resolution /> -->
       <span ng-if= "!collection.edit" > {{collection.resolution}}</span>
        </span>
</td>
												<td class="td-actions text-center">
											
<div class="buttons">
														<!-- button to show form -->
														<button type="button" class="btn btn-success"
															ng-click="editRow(collection,$index)"
															ng-show="!collection.edit">Edit</button>
														<!-- buttons to submit / cancel form -->
														<span ng-if="collection.edit">
															<button type="submit" class="btn btn-primary"
																ng-click="update(collection,$index)">Update</button>
											</tr>
										</tbody>
									</table>
								</div>
								<footer class="panel-footer panel-footer-list">
									<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
								</footer>
							</div>
						</div>
					</form>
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