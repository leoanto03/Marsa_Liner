<style>
.toggleBlock-currsor {
	cursor: pointer;
}

#otherBlock table>tbody>tr>td {
	padding: 2px !important;
}

.ngdialog-overlay {
	
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 96%;
	position: absolute;
	top: 3%;
	left: 2%;
	margin: 0 auto;
}

.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}
</style>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
<div class="panel panel-default panel-default-list"
		st-table="displayedCollection1" st-safe-src="rowCollection1">
		<security:authorize access="hasRole('${form_code}_${search}')" var="isSearch" />
		
 <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
 <div class="row  m-n">
<div class="col-md-5 padding-right-0 padding-left-0 header-with-breadcrumb font-bold" style="font-size: 18px;">
 Container Details
  </div>
<div class="col-md-6 text-right padding-right-0">
   <div class="row">
    <div class="col-md-6 p-r-3">
</div>
<div class="col-md-6  p-l-0">
     <c:choose>
      <c:when test="${isSearch}">
       <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
      </c:when>
      <c:otherwise>
       <input type="text"  st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
      </c:otherwise>
     </c:choose>
    </div>
    </div>
    </div>
</div>
</div>
	   <div class="panel-body" st-table="displayedCollection1" st-safe-src="rowCollection1" style="background: #2d89c5bf;color: #fff;">
   <div class="row pl2pc pr10pc" >

     <div class="col-md-6">
      <div class="form-group">
       <div class="col-md-12">
<label class="col-md-5 control-label"><b>Container No.</b></label><span >{{dummy}}</span>
							
       </div>
      </div>
     </div>
     <div class="col-md-6">
     
<!--       <div class="form-group">
       <div class="col-md-12">
<label class="col-md-5 control-label"><b>Created Date :</b></label><span >{{created_date2}}</span>
       </div>
      </div> -->
     </div>

     <div class="col-md-6">
      <div class="form-group">
       <div class="col-md-7">
       </div>
      </div>
     </div>
 </div></div>

<div class="wrapper-md">

		<div class="panel-body float-left padding-10" style="width: 100%;">
			 <div class="table-responsive" " border: 2px solid #CCC;">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead style="background-color: #e2e2e2;">
						<tr>
							
 							<th class="width_15">SlotMsgId</th>
                             <th class="width_15">Voyage</th>
 							<th class="width_15">Customer</th>
                            <th class="width_15">POL</th>
                             <th class="width_15" >POD</th>
							 <th class="width_15">FPOD</th>
 							 <th class="width_15">Created Date</th>
<!-- <th class="width_18">Created Date</th> -->
							</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in displayedCollection1">
	
						

							<td class="sorting" data-toggle="tooltip"
												title="{{item.cmsCode}}">{{item.slot_msg_id}}</td>
                               <td class="sorting" data-toggle="tooltip"
												title="{{item.status}}">{{item.voyage_no}}</td>
                           
								  <td class="sorting" data-toggle="tooltip"
												title="{{item.pol}}">{{item.mlo_shrt_name}}</td>
								  <td class="sorting" data-toggle="tooltip"
												title="{{item.pod}}">{{item.pol}}</td>
								  <td class="sorting" data-toggle="tooltip"
												title="{{item.vessel}}">{{item.pod}}</td>
                                   <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.fpod}}</td>
                                    <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.created_date}}</td>
						     <!--   <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.created_date}}</td> -->
						</tr>
                     </tbody>
				</table>
			</div> 
			
		</div>
		<br>
		<br>
	<!-- 	<div class="model-footer" style="padding-left:46%;padding-top:29%">
<button class="btn btn-danger" ng-click="closeUpload()"><i class="fa fa-close"></i>Cancel</button>
		</div> -->
		
		<!-- end widget content -->
	</div>
	
<div class="wrapper-md">

		<div class="panel-body float-left padding-10"  st-table="displayedCollection2" st-safe-src="rowCollection2" style="width: 100%;">
			 <div class="table-responsive" " border: 2px solid #CCC;">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead style="background-color: #e2e2e2;">
						<tr>
							
 							<th class="width_15">AgentVoyageNo</th>
                             <th class="width_15">CurrentVoyage</th>
 							<th class="width_15">CurrentVessel</th>
                            <th class="width_15">RotationNumber</th>
                             <th class="width_15" >OriginPort</th>
                              <th class="width_15">LoadPort</th>
							 <th class="width_15">DistinctPort</th>
							  <th class="width_15">Created Date</th>
 						

							</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in displayedCollection2">
	
						

							<td class="sorting" data-toggle="tooltip"
												title="{{item.cmsCode}}">{{item.agent_voyage_number}}</td>
                               <td class="sorting" data-toggle="tooltip"
												title="{{item.status}}">{{item.curr_voyage}}</td>
                           
								  <td class="sorting" data-toggle="tooltip"
												title="{{item.pol}}">{{item.curr_vessel}}</td>
								  <td class="sorting" data-toggle="tooltip"
												title="{{item.pod}}">{{item.rotation_number}}</td>
								  <td class="sorting" data-toggle="tooltip"
												title="{{item.vessel}}">{{item.origin_port}}</td>
                                   <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.load_port}}</td>
                                 <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.distination_port}}</td>
						  <td class="sorting" data-toggle="tooltip"
												title="{{item.voyage}}">{{item.created_date}}</td>
						</tr>
                     </tbody>
				</table>
			</div> 
			
		</div>
		<br>
		<br>
		<div class="model-footer" style="padding-left:46%;padding-top:29%">
<button class="btn btn-danger" ng-click="closeUpload()"><i class="fa fa-close"></i>Cancel</button>
		</div>
		
		<!-- end widget content -->
	</div>
</div>

</div>
