<style>
.field_set {
	border-color: #606060;
	border-style: solid;
}

.setBorder {
	border-style: solid;
	border-width: 1px;
}

/* a:link {
	//color: #200000;
} */
/* a:link {
	text-decoration: none;
} */
a:visited {
	text-decoration: none;
}

.displaynone {
	display: none;
}

.displayblock {
	display: inline-block;
}
/* .nav>li>a {
    position: relative;
    display: block;
    padding: 14px 10px;
} */
a:hover {
	text-decoration: underline;
}

.ngdialog-content {
	background: #fff !important;
}

.tab-head {
	background: dodgerblue !important;
	color: black;
}

div#dependVisa1>ul {
	margin-left: -43% !important;
}

div#dependVisa>ul {
	margin-top: -75% !important;
}
</style>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/templates/panel-header-form.jsp"%>
		<div class="panel-body">
			
			<form class="form-horizontal" name="territoryForm" id="profileForm"
				novalidate method="post" ng-init="setForm(this);">
				<div class="row" >
					<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10">
						
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group ">
									<label class="col-md-4 control-label">Current Sales Person  <span
									style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="salespersonList"
											property="territory.salespersonFrom1"
											ng-model="territory.salespersonFrom1"
											 
											friendly-name="Territory Person" name="Territory Person"
											form-name="territoryForm"  validation="required" disabled="true"></selectivity>

									</div>
								</div>
								
								
						
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group ">
									<label class="col-md-4 control-label">New Sales Person  <span
									style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="salesPersonListNew"
											property="territory.salespersonTo"
											ng-model="territory.salespersonTo"
											 
											friendly-name="New  Person" name="Territory Person"
											form-name="territoryForm"  validation="required" ></selectivity>

									</div>
								</div>
								<button class="btn btn-success" type="button"
								data-ng-click="createNewSP()" style="margin-left: 56%;">
								<i class="fa fa-plus"></i> Add
							</button>
							<span>Create New Sales person using Add Button</span>
								
								
						
						</div>
				</div>
			 
				    <div class="col-md-12">
				       <label class="col-md-4 control-label" style="font-weight: bold;margin-left: 2%;">Note :
						<i class="fa fa-square" aria-hidden="true" style="color: red;"></i> 
						  <span style="color: red;font-weight: bold;" >Inactive Customers</span> </label>
					</div>
 
					<div class="table-responsive" style="border: 1px solid #CCC; width:50% ;margin-left: 24%;margin-top: 7%;">
						<div class="panel panel-default panel-default-list"st-table="displayedCollection">
							<div class="panel-body " style="width: 100%;">
								<div class="table-responsive">
								<br>
 									
								 
									<table id="dt_basic"
										class="table table-striped table-bordered table-hover dataTable no-footer"
										role="grid" aria-describedby="dt_basic_info">
										<thead class="dataTables-Main-Head">
											<tr role="row">
 									<th class="width_1 text-center"><label
								  class="i-checks m-b-none">
									<input type="checkbox" ng-model="selection"
									data-ng-click="selectall(selection)"><i style="margin-left: -43px;"></i>
							</label> </th>
 							<th class="width_2">SL No</th>
 							<th class="sorting width_4">Customer</th>
  										 

											</tr>
										</thead>

										<tbody class="dataTables-Main-Body">
											<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
												ng-repeat="(trIndex, row) in customerList">
												
												<td><label class="i-checks m-b-none"> <input
										          type="checkbox" ng-model="row.select1" id="section{{trIndex}}"><i></i></label></td>
 
                                    	        <td  ng-style="(row.activeFlag == false && {'color': 'red'})" class="sorting " style = "text-align:center" data-toggle="tooltip">{{$index+1}}</td>
 										       
 										        <td ng-style="(row.activeFlag == false && {'color': 'red'})"><span tooltip="{{row.customerCode}}" class="tool-tip-span"
											        ng-model="row.customerCode">{{row.customerName}}</span></td>
												 

										</tbody>
									</table>

								</div>

							</div>
						</div>

					</div>
  
				
			
					<div class="row" align="center" >
						<div class="col-md-12" style="padding-bottom: 10%;margin-top: 45px;">
							<button class="btn btn-success" type="button"
								ng-click="changesalesperson(territory,customerList)">
								<i class="fa fa-save"></i> Change 
							</button>
							<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							
							<button class="btn btn-danger" type="button"
								data-ng-click="cancel();">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				
			</form>
			
</div>
</div>
</div>
		