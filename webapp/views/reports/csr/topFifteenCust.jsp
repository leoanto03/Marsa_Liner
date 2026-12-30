<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Insert title here</title>
</head>
<body>
	<div class="row">
		<div class="col-sm-12">
			<h3 class="text-center" data-ng-model="year">TOP 15 CUSTOMERS MARSALINER/XCL/OEL:{{years}}</h3>
		</div>
	</div>
		<div class="col-sm-12 m-b-sm">
			<div class="form-group">
			<div class="col-md-4 col-sm-offset-4">
			<div class="col-md-3">
				<label class="control-label">
					Select Year </label>
					</div>
				<div class="col-sm-5">
					<select class="form-control input-sm"  
						 name="year" 
						 data-ng-model="years"  ng-options="year.id as year.text for year in yearList"
						data-ng-change="getList();">
						<option"></option>
					</select>
				</div>
			</div>
		</div>
	</div>
	<div class="row">
		<div class="col-sm-12 col-md-4">
			<div class="table-responsive ">
				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="text-center">MARSALINER</th>
						</tr>
					</thead>
				</table>
				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th>S.No</th>
							<th>MLO</th>
							<th>MARSALINER</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
				     <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="ssfObj in ssfList">
				      <td class="width_20">{{$index+1}}</td>
				       <td class="width_20">{{ssfObj.ssf}}</td>
				       <td class="width_20">{{ssfObj.value}}</td>
				      </tr>
     			</tbody>
				</table>
			</div>
		</div>
		<div class="col-sm-12 col-md-4">
			<table
				class="table table-striped b-t b-light table-hover dataTable no-footer">
				<thead class="dataTables-Main-Head">
					<tr>
						<th class="text-center">XCL</th>
					</tr>
				</thead>
			</table>
			<table
				class="table table-striped b-t b-light table-hover dataTable no-footer">
				<thead class="dataTables-Main-Head">
					<tr>
						<th>S.No</th>
						<th>MLO</th>
						<th>XCL</th>
					</tr>
				</thead>
				<tbody class="dataTables-Main-Body">
				     <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="xclObj in xclList">
				      <td class="width_20">{{$index+1}}</td>
				       <td class="width_20">{{xclObj.xcl}}</td>
				       <td class="width_20">{{xclObj.value}}</td>
				      </tr>
     </tbody>
			</table>
		</div>
		<div class="col-sm-12 col-md-4">
			<table
				class="table table-striped b-t b-light table-hover dataTable no-footer">
				<thead class="dataTables-Main-Head">
					<tr>
						<th class="text-center">OEL</th>
					</tr>
				</thead>
			</table>
			<table
				class="table table-striped b-t b-light table-hover dataTable no-footer">
				<thead class="dataTables-Main-Head">
					<tr>
						<th>S.No</th>
						<th>MLO</th>
						<th>OEL</th>
					</tr>
				</thead>
				<tbody class="dataTables-Main-Body">
				     <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="oelObj in oelList">
				      <td class="width_20">{{$index+1}}</td>
				       <td class="width_20">{{oelObj.oel}}</td>
				       <td class="width_20">{{oelObj.value}}</td>
				      </tr>
     </tbody>
			</table>
		</div>
	</div>
</body>
</html>